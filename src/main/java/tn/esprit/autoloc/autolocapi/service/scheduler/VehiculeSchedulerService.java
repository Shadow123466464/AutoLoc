package tn.esprit.autoloc.autolocapi.service.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VehiculeSchedulerService {

    private final IReservationRepository reservationRepository;
    private final IVehiculeRepository vehiculeRepository;

    @Scheduled(cron = "0 0 1 * * *")
    @Transactional
    public void terminerLocationsEtLibererVehicules() {
        LocalDateTime maintenant = LocalDateTime.now();

        for (Reservation reservation : reservationRepository.findAll()) {
            if (reservation.getStatut() == StatutReservation.CONFIRMEE
                    && reservation.getDateFin() != null
                    && !reservation.getDateFin().isAfter(maintenant)) {
                reservation.setStatut(StatutReservation.TERMINEE);

                if (reservation.getVehicule() != null) {
                    reservation.getVehicule().setStatut(StatutVehicule.DISPONIBLE);
                    vehiculeRepository.save(reservation.getVehicule());
                }
            }
        }
    }
}
