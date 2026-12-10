package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record ReservationWithContratRequestDTO(
        @NotNull LocalDateTime dateDebut,
        @NotNull LocalDateTime dateFin,
        @NotNull LocalDate dateSignature,
        Long clientId,
        Long vehiculeId,
        BigDecimal montantTotal,
        Boolean valide) {
}
