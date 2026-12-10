package tn.esprit.autoloc.autolocapi.service.scheduler;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.repository.IContratRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ContratSchedulerService {

    private static final Logger logger = LoggerFactory.getLogger(ContratSchedulerService.class);
    private final IContratRepository contratRepository;

    @Scheduled(cron = "0 0 7 * * MON-FRI")
    @Transactional(readOnly = true)
    public void identifierContratsArrivantAEcheance() {
        LocalDateTime maintenant = LocalDateTime.now();
        LocalDateTime limite = maintenant.plusHours(48);

        contratRepository.findAll().stream()
                .filter(contrat -> contrat.getReservation() != null)
                .filter(contrat -> {
                    LocalDateTime dateFin = contrat.getReservation().getDateFin();
                    return dateFin != null && !dateFin.isBefore(maintenant) && !dateFin.isAfter(limite);
                })
                .forEach(contrat -> logger.warn(
                        "Le contrat {} arrive à échéance le {} (réservation {}).",
                        contrat.getIdContrat(),
                        contrat.getReservation().getDateFin(),
                        contrat.getReservation().getIdReservation()));
    }
}
