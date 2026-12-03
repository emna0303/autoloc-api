package tn.esprit.autolocapi.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tn.esprit.autolocapi.domain.Contrat;
import tn.esprit.autolocapi.repository.IContratRepository;
@Service
@RequiredArgsConstructor
@Slf4j
public class ContratSchedulerService {

    private final IContratRepository contratRepository;

    @Scheduled(cron = "0 0 7 * * MON-FRI")
    @Transactional(readOnly = true)
    public void identifierContratsEcheance() {
        LocalDate today = LocalDate.now();
        List<Contrat> contrats = contratRepository
                .findByValideTrueAndReservationDateFinBetween(today, today.plusDays(2));

        log.info("{} contrat(s) arrivent à échéance sous 48h", contrats.size());
        contrats.forEach(c -> log.info("Contrat {} - fin le {}",
                c.getIdContrat(), c.getReservation().getDateFin()));
    }
}