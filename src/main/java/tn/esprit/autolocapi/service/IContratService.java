package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.web.dto.ContratDTO;
import java.time.LocalDate;

import java.util.List;
import tn.esprit.autolocapi.web.dto.ContratRequest;
import tn.esprit.autolocapi.web.dto.ContratResponse;

public interface IContratService {
    ContratResponse create(ContratRequest request);
    List<ContratResponse> findAll();
    ContratResponse findById(Long id);
    ContratResponse update(Long id, ContratRequest request);
    void delete(Long id);

    ContratDTO affecterContratAReservation(LocalDate dateSignature, LocalDate dateDebut, LocalDate dateFin);

    List<ContratResponse> findByClient(String nom, String prenom);

    List<ContratResponse> findContratsEcheance(int heures);
}
