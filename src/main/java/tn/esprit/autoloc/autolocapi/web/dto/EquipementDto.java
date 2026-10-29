package tn.esprit.autoloc.autolocapi.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EquipementDto(Long idEquipement,
                            @NotBlank @Size(max = 100) String libelle) {
}
