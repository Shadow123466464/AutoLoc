package tn.esprit.autoloc.autolocapi.service.scheduler;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.autolocapi.domain.Reservation;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.repository.IReservationRepository;
import tn.esprit.autoloc.autolocapi.repository.IVehiculeRepository;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class VehiculeSchedulerServiceTest {

    @Test
    void terminatesConfirmedRentalEndingTodayAndMakesVehicleAvailable() {
        IReservationRepository reservationRepository = mock(IReservationRepository.class);
        IVehiculeRepository vehiculeRepository = mock(IVehiculeRepository.class);
        VehiculeSchedulerService service =
                new VehiculeSchedulerService(reservationRepository, vehiculeRepository);

        Vehicule vehicule = new Vehicule();
        vehicule.setStatut(StatutVehicule.LOUE);
        Reservation reservation = new Reservation();
        reservation.setDateFin(LocalDateTime.now().minusMinutes(1));
        reservation.setStatut(StatutReservation.CONFIRMEE);
        reservation.setVehicule(vehicule);
        when(reservationRepository.findAll()).thenReturn(List.of(reservation));

        service.terminerLocationsEtLibererVehicules();

        assertEquals(StatutReservation.TERMINEE, reservation.getStatut());
        assertEquals(StatutVehicule.DISPONIBLE, vehicule.getStatut());
        verify(vehiculeRepository).save(vehicule);
    }
}
