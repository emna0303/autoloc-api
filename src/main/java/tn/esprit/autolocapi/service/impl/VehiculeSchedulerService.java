package tn.esprit.autolocapi.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.domain.StatutReservation;
import tn.esprit.autolocapi.domain.StatutVehicule;
import tn.esprit.autolocapi.repository.IReservationRepository;
@Service
@RequiredArgsConstructor
@Slf4j
public class VehiculeSchedulerService {

    private final IReservationRepository reservationRepository;

    @Scheduled(cron = "0 0 1 * * *")
    @Transactional
    public void cloturerLocationsTerminees() {
        List<Reservation> terminees = reservationRepository.findByDateFinBeforeAndStatutNotIn(
                LocalDate.now(), List.of(StatutReservation.TERMINEE, StatutReservation.ANNULEE));

        for (Reservation r : terminees) {
            r.setStatut(StatutReservation.TERMINEE);
            r.getVehicule().setStatut(StatutVehicule.DISPONIBLE);
        }
        reservationRepository.saveAll(terminees);
        log.info("{} location(s) clôturée(s)", terminees.size());
    }
}