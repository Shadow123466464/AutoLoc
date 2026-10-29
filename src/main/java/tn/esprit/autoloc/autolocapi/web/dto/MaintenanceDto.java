package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record MaintenanceDto(Long idMaintenance,
                             @NotNull @PastOrPresent LocalDate dateDebut,
                             @NotNull LocalDate dateFin,
                             @NotBlank @Size(max = 500) String description,
                             @NotNull Long vehiculeId) {
}
