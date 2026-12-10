package tn.esprit.autoloc.autolocapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.autolocapi.domain.Agence;
import tn.esprit.autoloc.autolocapi.exception.ResourceNotFoundException;
import tn.esprit.autoloc.autolocapi.repository.IAgenceRepository;
import tn.esprit.autoloc.autolocapi.service.IAgenceService;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceDto;
import tn.esprit.autoloc.autolocapi.web.dto.AgenceRevenueDto;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;

    @Override
    public Agence addAgence(Agence agence) {
        agence.setIdAgence(null);
        return agenceRepository.save(agence);
    }

    @Override
    public Agence updateAgence(Agence agence) {
        if (agence.getIdAgence() == null) {
            throw new IllegalArgumentException("idAgence must not be null for update");
        }
        if (!agenceRepository.existsById(agence.getIdAgence())) {
            throw new ResourceNotFoundException("Agence", agence.getIdAgence());
        }
        return agenceRepository.save(agence);
    }

    @Override
    public Agence retrieveAgence(Long idAgence) {
        return agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));
    }

    @Override
    public List<Agence> retrieveAllAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public void removeAgence(Long idAgence) {
        retrieveAgence(idAgence);
        agenceRepository.deleteById(idAgence);
    }

    @Override
    public List<AgenceDto> rechercherAgencesAvecContratSuperieurA(BigDecimal montant) {
        return agenceRepository.findDistinctByVehicules_Reservations_Contrat_MontantTotalGreaterThan(montant)
                .stream().map(tn.esprit.autoloc.autolocapi.web.dto.ApiDtoMapper::toDto).toList();
    }

    @Override
    public List<AgenceRevenueDto> chiffreAffairesParAgence() {
        return agenceRepository.findChiffreAffairesParAgence();
    }
}