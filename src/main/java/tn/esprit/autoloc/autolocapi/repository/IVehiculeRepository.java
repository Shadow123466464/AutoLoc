package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.autolocapi.domain.Vehicule;
import tn.esprit.autoloc.autolocapi.web.dto.VehiculeDto;

import java.time.LocalDateTime;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    java.util.Optional<Vehicule> findByImmatriculation(String immatriculation);

    @Query("""
            select new tn.esprit.autoloc.autolocapi.web.dto.VehiculeDto(
                v.idVehicule, v.immatriculation, v.marque, v.modele, v.categorie,
                v.tarifJournalier, v.statut, v.agence.idAgence)
            from Vehicule v
            where v.agence.ville = :ville
                and v.categorie = :categorie
                and v.statut = tn.esprit.autoloc.autolocapi.domain.StatutVehicule.DISPONIBLE
                and not exists (
                    select r.idReservation
                    from Reservation r
                    where r.vehicule = v
                        and r.statut <> tn.esprit.autoloc.autolocapi.domain.StatutReservation.ANNULEE
                        and r.dateDebut <= :dateFin
                        and r.dateFin >= :dateDebut
                )
            """)
    List<VehiculeDto> findVehiculesDisponibles(
            @Param("ville") String ville,
            @Param("categorie") tn.esprit.autoloc.autolocapi.domain.CategorieVehicule categorie,
            @Param("dateDebut") LocalDateTime dateDebut,
            @Param("dateFin") LocalDateTime dateFin);
}