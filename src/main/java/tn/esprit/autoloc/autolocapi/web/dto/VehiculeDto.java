package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import tn.esprit.autoloc.autolocapi.domain.CategorieVehicule;
import tn.esprit.autoloc.autolocapi.domain.StatutVehicule;

public record VehiculeDto(Long idVehicule,
                          @NotBlank @Size(max = 20) String immatriculation,
                          @NotBlank @Size(max = 50) String marque,
                          @NotBlank @Size(max = 50) String modele,
                          @NotNull CategorieVehicule categorie,
                          @NotNull @DecimalMin(value = "0.0") BigDecimal tarifJournalier,
                          @NotNull StatutVehicule statut,
                          @NotNull Long agenceId) {
}
