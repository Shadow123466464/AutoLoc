package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeDto;

import java.time.LocalDateTime;
import java.util.List;

public interface IVehiculeService {
    Vehicule addVehicule(Vehicule vehicule);
    Vehicule updateVehicule(Vehicule vehicule);
    Vehicule retrieveVehicule(Long idVehicule);
    List<Vehicule> retrieveAllVehicules();
    void removeVehicule(Long idVehicule);
    VehiculeDto affecterVehiculeAEquipement(Long idVehicule, Long idEquipement);
    VehiculeDto affecterMaintenanceAvehicule(String description, String immatriculation);
    List<VehiculeDto> rechercherVehiculesDisponibles(String ville,
            tn.esprit.autoloc.autolocapi.domain.CategorieVehicule categorie,
            LocalDateTime dateDebut, LocalDateTime dateFin);
}