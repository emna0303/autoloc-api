package tn.esprit.autolocapi.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.domain.StatutReservation;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    Optional<Reservation> findFirstByDateDebutAndDateFin(LocalDate dateDebut, LocalDate dateFin);

    List<Reservation> findByDateFinBeforeAndStatutNotIn(LocalDate date, Collection<StatutReservation> statuts);
}