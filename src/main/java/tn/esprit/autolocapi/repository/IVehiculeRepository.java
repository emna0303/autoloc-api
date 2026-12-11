package tn.esprit.autolocapi.repository;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.time.LocalDate;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapi.domain.Vehicule;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    Optional<Vehicule> findByImmatriculation(String immatriculation);

    // ===== JPQL =====
    // 1. Vehicules disponibles pour une ville, une categorie et une periode, sans reservation chevauchante
    //    (une reservation annulee ne bloque pas le vehicule)
    @Query("SELECT v FROM Vehicule v "
            + "WHERE v.agence.ville = :ville AND v.categorie = :categorie "
            + "AND NOT EXISTS (SELECT r.idReservation FROM Reservation r "
            + "                WHERE r.vehicule = v "
            + "                AND r.statut <> tn.esprit.autolocapi.domain.StatutReservation.ANNULEE "
            + "                AND r.dateDebut <= :dateFin AND r.dateFin >= :dateDebut)")
    List<Vehicule> findVehiculesDisponibles(@Param("ville") String ville,
                                            @Param("categorie") CategorieVehicule categorie,
                                            @Param("dateDebut") LocalDate dateDebut,
                                            @Param("dateFin") LocalDate dateFin);
}
