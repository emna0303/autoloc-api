package tn.esprit.autolocapi.web.dto;

import java.math.BigDecimal;

public record AgenceChiffreAffairesDTO(
        Long idAgence,
        String nom,
        BigDecimal chiffreAffaires) {
}
