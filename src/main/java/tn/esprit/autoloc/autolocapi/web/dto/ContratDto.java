package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ContratDto(Long idContrat,
                         @NotNull @PastOrPresent LocalDate dateSignature,
                         @NotNull @DecimalMin(value = "0.0") BigDecimal montantTotal,
                         @NotNull Boolean valide,
                         @NotNull Long reservationId) {
}
