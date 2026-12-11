package tn.esprit.autolocapi.web.dto;

public record ClientTopReservationsDTO(
        Long idClient,
        String nom,
        String prenom,
        Long nombreReservations) {
}
