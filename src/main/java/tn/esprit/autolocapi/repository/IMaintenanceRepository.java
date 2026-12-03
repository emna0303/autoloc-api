package tn.esprit.autolocapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapi.domain.Maintenance;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {

    Optional<Maintenance> findFirstByDescription(String description);
}
