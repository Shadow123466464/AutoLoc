package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;

public record ReservationDto(Long idReservation,
                             @NotNull LocalDateTime dateDebut,
                             @NotNull LocalDateTime dateFin,
                             @NotNull StatutReservation statut,
                             @NotNull Long clientId,
                             @NotNull Long vehiculeId) {
}
