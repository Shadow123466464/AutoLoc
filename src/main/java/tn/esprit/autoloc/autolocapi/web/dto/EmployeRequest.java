package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EmployeRequest(@NotBlank @Size(max = 100) String nom,
                             @NotBlank @Size(max = 100) String prenom) {
}
