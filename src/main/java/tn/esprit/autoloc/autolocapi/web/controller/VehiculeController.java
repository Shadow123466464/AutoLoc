package tn.esprit.autoloc.autolocapi.web.controller;

import lombok.RequiredArgsConstructor;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.autolocapi.service.IVehiculeService;
import tn.esprit.autoloc.autolocapi.web.dto.*;

import java.util.List;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {
    private final IVehiculeService service;

    @GetMapping
    public List<VehiculeDto> findAll() {
        return service.retrieveAllVehicules().stream().map(ApiDtoMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public VehiculeDto findById(@PathVariable Long id) {
        return ApiDtoMapper.toDto(service.retrieveVehicule(id));
    }

    @PostMapping
    public ResponseEntity<VehiculeDto> create(@Valid @RequestBody VehiculeDto value) {
        return ResponseEntity.status(201).body(ApiDtoMapper.toDto(service.addVehicule(ApiDtoMapper.toEntity(value))));
    }

    @PutMapping("/{id}")
    public VehiculeDto update(@PathVariable Long id, @Valid @RequestBody VehiculeDto value) {
        VehiculeDto request = new VehiculeDto(id, value.immatriculation(), value.marque(), value.modele(),
                value.categorie(), value.tarifJournalier(), value.statut(), value.agenceId());
        return ApiDtoMapper.toDto(service.updateVehicule(ApiDtoMapper.toEntity(request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.removeVehicule(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/equipement/{idEquipement}")
    public VehiculeDto affecterEquipement(@PathVariable Long id, @PathVariable Long idEquipement) {
        return service.affecterVehiculeAEquipement(id, idEquipement);
    }

    @PostMapping("/maintenance")
    public VehiculeDto affecterMaintenance(@RequestParam String description,
                                            @RequestParam String immatriculation) {
        return service.affecterMaintenanceAvehicule(description, immatriculation);
    }

    @GetMapping("/disponibles")
    public List<VehiculeDto> rechercherDisponibles(
            @RequestParam String ville,
            @RequestParam tn.esprit.autoloc.autolocapi.domain.CategorieVehicule categorie,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateDebut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateFin) {
        return service.rechercherVehiculesDisponibles(ville, categorie, dateDebut, dateFin);
    }
}
