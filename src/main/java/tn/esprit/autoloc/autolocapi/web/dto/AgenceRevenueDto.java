package tn.esprit.autoloc.autolocapi.web.dto;

import java.math.BigDecimal;

public record AgenceRevenueDto(Long agenceId, String nomAgence, BigDecimal chiffreAffaires) {
}
