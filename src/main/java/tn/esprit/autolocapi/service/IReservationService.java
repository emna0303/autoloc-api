package tn.esprit.autolocapi.service;
import java.time.LocalDate;

import tn.esprit.autolocapi.web.dto.ReservationResponseDTO;
import tn.esprit.autolocapi.web.dto.ReservationWithContratRequestDTO;

import java.util.List;
import tn.esprit.autolocapi.web.dto.ReservationRequest;
import tn.esprit.autolocapi.web.dto.ReservationResponse;

public interface IReservationService {
    ReservationResponse create(ReservationRequest request);
    List<ReservationResponse> findAll();
    ReservationResponse findById(Long id);
    ReservationResponse update(Long id, ReservationRequest request);
    void delete(Long id);

    ReservationResponseDTO affecterReservationAClient(Long idReservation, String nom, String prenom);
    ReservationResponseDTO creerReservationEtContratAssocie(ReservationWithContratRequestDTO requestDTO);

    List<ReservationResponse> findByClientEtVehiculeEtPeriodeFin(Long clientId, Long vehiculeId,
                                                                 LocalDate dateFinDebut, LocalDate dateFinFin);
}
