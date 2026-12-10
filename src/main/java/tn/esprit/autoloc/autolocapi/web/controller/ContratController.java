package tn.esprit.autoloc.autolocapi.web.controller;

import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IContratService;
import tn.esprit.autoloc.autolocapi.web.dto.*;

import java.util.List;

@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@Tag(name = "Contrats", description = "Gestion des contrats de location")
public class ContratController {
    private final IContratService service;

    @GetMapping
    @Operation(summary = "Lister les contrats")
    public List<ContratDto> findAll() {
        return service.retrieveAllContrats().stream().map(ApiDtoMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un contrat")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Contrat trouvé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")})
    public ContratDto findById(@PathVariable Long id) {
        return ApiDtoMapper.toDto(service.retrieveContrat(id));
    }

    @PostMapping
    @Operation(summary = "Créer un contrat")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Contrat créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides")})
    public ResponseEntity<ContratDto> create(@Valid @RequestBody ContratDto value) {
        return ResponseEntity.status(201).body(ApiDtoMapper.toDto(service.addContrat(ApiDtoMapper.toEntity(value))));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un contrat")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Contrat modifié"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")})
    public ContratDto update(@PathVariable Long id, @Valid @RequestBody ContratDto value) {
        ContratDto request = new ContratDto(id, value.dateSignature(), value.montantTotal(),
                value.valide(), value.reservationId());
        return ApiDtoMapper.toDto(service.updateContrat(ApiDtoMapper.toEntity(request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un contrat")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Contrat supprimé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")})
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.removeContrat(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/avec-reservation")
    public ContratDto affecterReservation(@RequestParam java.time.LocalDate dateSignature,
                                           @RequestParam java.time.LocalDateTime dateDebut,
                                           @RequestParam java.time.LocalDateTime dateFin) {
        return service.affecterContratAReservation(dateSignature, dateDebut, dateFin);
    }

    @GetMapping("/client")
    public List<ContratDto> contratsDuClient(@RequestParam String nom, @RequestParam String prenom) {
        return service.rechercherContratsClient(nom, prenom);
    }

    @GetMapping("/echeance")
    public List<ContratDto> contratsArrivantAEcheance(@RequestParam long heures) {
        return service.rechercherContratsArrivantAEcheance(heures);
    }
}
