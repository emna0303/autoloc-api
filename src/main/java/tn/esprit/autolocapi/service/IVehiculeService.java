package tn.esprit.autolocapi.service;
import tn.esprit.autolocapi.domain.CategorieVehicule;
import java.time.LocalDate;

import tn.esprit.autolocapi.web.dto.VehiculeDTO;

import java.util.List;
import tn.esprit.autolocapi.web.dto.VehiculeRequest;
import tn.esprit.autolocapi.web.dto.VehiculeResponse;

public interface IVehiculeService {
    VehiculeResponse create(VehiculeRequest request);
    List<VehiculeResponse> findAll();
    VehiculeResponse findById(Long id);
    VehiculeResponse update(Long id, VehiculeRequest request);
    void delete(Long id);

    VehiculeDTO affecterVehiculeAEquipement(Long idVehicule, Long idEquipement);
    VehiculeDTO affecterMaintenanceAvehicule(String description, String immatriculation);

    List<VehiculeResponse> findVehiculesDisponibles(String ville, CategorieVehicule categorie,
                                                    LocalDate dateDebut, LocalDate dateFin);
}
