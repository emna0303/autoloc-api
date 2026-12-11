package tn.esprit.autolocapi.repository;
import tn.esprit.autolocapi.web.dto.ClientTopReservationsDTO;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;
import java.util.List;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapi.domain.Client;

public interface IClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findFirstByNomAndPrenom(String nom, String prenom);

    // ===== JPQL =====
    // 4. Clients classes par nombre de reservations (le Pageable limite le resultat : top N)
    @Query("SELECT new tn.esprit.autolocapi.web.dto.ClientTopReservationsDTO(c.idClient, c.nom, c.prenom, COUNT(r)) "
            + "FROM Reservation r JOIN r.client c "
            + "GROUP BY c.idClient, c.nom, c.prenom "
            + "ORDER BY COUNT(r) DESC, c.idClient ASC")
    List<ClientTopReservationsDTO> findTopClientsParReservations(Pageable pageable);
}
