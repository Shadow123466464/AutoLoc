package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservationWithContratRequestDTO(
        @NotNull LocalDate dateDebut,
        @NotNull LocalDate dateFin,
        @NotNull LocalDate dateSignature,
        Long clientId,
        Long vehiculeId,
        BigDecimal montantTotal,
        Boolean valide) {
}
