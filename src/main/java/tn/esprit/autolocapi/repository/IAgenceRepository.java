package tn.esprit.autolocapi.repository;
import java.util.List;
import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapi.domain.Agence;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // ===== Keywords =====
    // 3. Agences ayant au moins un contrat dont le montant total depasse un montant donne
    //    (Agence -> vehicules -> reservations -> contrat -> montantTotal)
    List<Agence> findDistinctByVehiculesReservationsContratMontantTotalGreaterThan(BigDecimal montant);
}
