package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import java.math.BigDecimal;
import java.time.LocalDate;
import tn.esprit.autoloc.autolocapi.domain.ModePaiement;

public record PaiementDto(Long idPaiement,
                          @NotNull @DecimalMin(value = "0.0") BigDecimal montant,
                          @NotNull @PastOrPresent LocalDate datePaiement,
                          @NotNull ModePaiement modePaiement,
                          @NotNull Long contratId) {
}
