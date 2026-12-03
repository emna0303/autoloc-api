package tn.esprit.autolocapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapi.domain.Client;

public interface IClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findFirstByNomAndPrenom(String nom, String prenom);
}
