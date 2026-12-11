package tn.esprit.autolocapi.web.controller;

import org.springframework.web.bind.annotation.RequestParam;
import tn.esprit.autolocapi.web.dto.ContratDTO;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.web.dto.ContratRequest;
import tn.esprit.autolocapi.web.dto.ContratResponse;
import tn.esprit.autolocapi.service.IContratService;

@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@Tag(name = "Contrats", description = "Gestion des contrats de location")
public class ContratController {

    private final IContratService contratService;

    @Operation(summary = "Lister les contrats")
    @ApiResponse(responseCode = "200", description = "Liste des contrats")
    @GetMapping
    public List<ContratResponse> findAll() { return contratService.findAll(); }

    @Operation(summary = "Consulter un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat trouvé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable") })
    @GetMapping("/{id}")
    public ContratResponse findById(@PathVariable Long id) { return contratService.findById(id); }

    @Operation(summary = "Créer un contrat (avec ses paiements)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Contrat créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides") })
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratResponse create(@Valid @RequestBody ContratRequest request) { return contratService.create(request); }

    @Operation(summary = "Modifier un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat modifié"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable") })
    @PutMapping("/{id}")
    public ContratResponse update(@PathVariable Long id, @Valid @RequestBody ContratRequest request) {
        return contratService.update(id, request);
    }

    @Operation(summary = "Supprimer un contrat (et ses paiements)")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Contrat supprimé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable") })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) { contratService.delete(id); }

    @Operation(summary = "Affecter un contrat à une réservation")
    @PutMapping("/reservation")
    public ContratDTO affecterContratAReservation(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateSignature,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin) {
        return contratService.affecterContratAReservation(dateSignature, dateDebut, dateFin);
    }

    @Operation(summary = "Lister les contrats d'un client (nom et prenom)")
    @GetMapping("/client")
    public List<ContratResponse> findByClient(@RequestParam String nom, @RequestParam String prenom) {
        return contratService.findByClient(nom, prenom);
    }

    @Operation(summary = "Contrats valides arrivant a echeance sous N heures")
    @GetMapping("/echeance")
    public List<ContratResponse> findContratsEcheance(@RequestParam int heures) {
        return contratService.findContratsEcheance(heures);
    }
}
