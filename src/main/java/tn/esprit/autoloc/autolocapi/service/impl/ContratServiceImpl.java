package tn.esprit.autoloc.autolocapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;
import tn.esprit.autoloc.autolocapi.service.IContratService;
import tn.esprit.autoloc.autolocapi.web.dto.ApiDtoMapper;
import tn.esprit.autoloc.autolocapi.web.dto.ContratDto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;

    @Override
    public Contrat addContrat(Contrat contrat) {
        requireValid(contrat);
        contrat.setIdContrat(null);
        return contratRepository.save(contrat);
    }

    @Override
    public Contrat updateContrat(Contrat contrat) {
        requireValid(contrat);
        Contrat existing = retrieveContrat(requireId(contrat.getIdContrat()));
        existing.setDateSignature(contrat.getDateSignature());
        existing.setMontantTotal(contrat.getMontantTotal());
        existing.setValide(contrat.getValide());
        existing.setReservation(contrat.getReservation());
        return contratRepository.save(existing);
    }

    @Override
    public Contrat retrieveContrat(Long idContrat) {
        return contratRepository.findById(idContrat)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", idContrat));
    }

    @Override
    public List<Contrat> retrieveAllContrats() {
        return contratRepository.findAll();
    }

    @Override
    public void removeContrat(Long idContrat) {
        retrieveContrat(idContrat);
        contratRepository.deleteById(idContrat);
    }

    @Override
    @Transactional
    public ContratDto affecterContratAReservation(LocalDate dateSignature, LocalDateTime dateDebut,
                                                   LocalDateTime dateFin) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(dateDebut);
        reservation.setDateFin(dateFin);
        reservation.setStatut(StatutReservation.EN_ATTENTE);
        Reservation savedReservation = reservationRepository.save(reservation);

        Contrat contrat = new Contrat();
        contrat.setDateSignature(dateSignature);
        contrat.setMontantTotal(BigDecimal.ZERO);
        contrat.setValide(false);
        contrat.setReservation(savedReservation);
        return ApiDtoMapper.toDto(contratRepository.save(contrat));
    }

    @Override
    public List<ContratDto> rechercherContratsClient(String nom, String prenom) {
        return contratRepository.findByReservation_Client_NomAndReservation_Client_Prenom(nom, prenom)
                .stream().map(ApiDtoMapper::toDto).toList();
    }

    @Override
    public List<ContratDto> rechercherContratsArrivantAEcheance(long heures) {
        if (heures <= 0) {
            throw new IllegalArgumentException("Le nombre d'heures doit être positif");
        }
        LocalDateTime maintenant = LocalDateTime.now();
        return contratRepository.findContratsArrivantAEcheance(maintenant, maintenant.plusHours(heures));
    }

    private void requireValid(Contrat contrat) {
        if (contrat == null || contrat.getMontantTotal() == null) {
            throw new IllegalArgumentException("Le montant total du contrat est obligatoire");
        }
        if (contrat.getMontantTotal().signum() < 0) {
            throw new IllegalArgumentException("Le montant total du contrat ne peut pas être négatif");
        }
    }

    private Long requireId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("idContrat ne doit pas être null pour une mise à jour");
        }
        return id;
    }
}
