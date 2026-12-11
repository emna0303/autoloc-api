package tn.esprit.autolocapi.repository;
import tn.esprit.autolocapi.web.dto.AgenceChiffreAffairesDTO;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;

import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapi.domain.Contrat;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    Optional<Contrat> findFirstByDateSignature(LocalDate dateSignature);

    List<Contrat> findByValideTrueAndReservationDateFinBetween(LocalDate debut, LocalDate fin);

    // ===== Keywords =====
    // 1. Contrats d'un client a partir de son nom et prenom (navigation Contrat -> Reservation -> Client)
    List<Contrat> findByReservationClientNomAndReservationClientPrenom(String nom, String prenom);

    // ===== JPQL =====
    // 2. Chiffre d'affaires (somme des montants de contrats) par agence
    @Query("SELECT new tn.esprit.autolocapi.web.dto.AgenceChiffreAffairesDTO(a.idAgence, a.nom, SUM(c.montantTotal)) "
            + "FROM Contrat c JOIN c.reservation r JOIN r.vehicule v JOIN v.agence a "
            + "GROUP BY a.idAgence, a.nom")
    List<AgenceChiffreAffairesDTO> chiffreAffairesParAgence();

    // 3. Contrats valides arrivant a echeance (fin de reservation) entre deux dates
    @Query("SELECT c FROM Contrat c JOIN c.reservation r "
            + "WHERE c.valide = true AND r.dateFin BETWEEN :debut AND :limite "
            + "ORDER BY r.dateFin ASC")
    List<Contrat> findContratsEcheance(@Param("debut") LocalDate debut, @Param("limite") LocalDate limite);
}
