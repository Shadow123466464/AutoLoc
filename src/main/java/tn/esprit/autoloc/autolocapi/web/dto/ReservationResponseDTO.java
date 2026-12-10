package tn.esprit.autoloc.autolocapi.web.dto;

import java.time.LocalDateTime;
import tn.esprit.autoloc.autolocapi.domain.StatutReservation;

public record ReservationResponseDTO(Long idReservation, LocalDateTime dateDebut, LocalDateTime dateFin,
                                     StatutReservation statut, Long clientId, Long vehiculeId,
                                     Long contratId) {
}
