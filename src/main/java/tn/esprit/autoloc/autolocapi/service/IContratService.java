package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.web.dto.ContratDto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface IContratService {
    Contrat addContrat(Contrat contrat);
    Contrat updateContrat(Contrat contrat);
    Contrat retrieveContrat(Long idContrat);
    List<Contrat> retrieveAllContrats();
    void removeContrat(Long idContrat);
    ContratDto affecterContratAReservation(LocalDate dateSignature, LocalDateTime dateDebut, LocalDateTime dateFin);
    List<ContratDto> rechercherContratsClient(String nom, String prenom);
    List<ContratDto> rechercherContratsArrivantAEcheance(long heures);
}