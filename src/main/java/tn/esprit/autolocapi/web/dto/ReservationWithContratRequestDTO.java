package tn.esprit.autolocapi.web.dto;

import jakarta.validation.constraints.*;
import tn.esprit.autolocapi.domain.StatutReservation;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ReservationWithContratRequestDTO(
        @NotNull LocalDate dateDebut,
        @NotNull LocalDate dateFin,
        @NotNull StatutReservation statut,
        @NotNull Long vehiculeId,
        @NotNull Long clientId,
        @NotNull LocalDate dateSignature,
        @NotNull @DecimalMin("0.00") BigDecimal montantTotal,
        boolean valide) {

    @AssertTrue(message = "La date de fin ne doit pas être antérieure à la date de début")
    public boolean isPeriodeValide() {
        return dateDebut == null || dateFin == null || !dateFin.isBefore(dateDebut);
    }
}
