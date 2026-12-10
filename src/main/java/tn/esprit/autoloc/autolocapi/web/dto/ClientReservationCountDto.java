package tn.esprit.autoloc.autolocapi.web.dto;

public record ClientReservationCountDto(Long clientId, String nom, String prenom, Long nombreReservations) {
}
