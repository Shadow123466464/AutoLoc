package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Contrat;
import tn.esprit.autoloc.autolocapi.web.dto.ContratDto;

import java.time.LocalDateTime;
import java.util.List;

public interface IContratRepository extends JpaRepository<Contrat, Long> {
    List<Contrat> findByReservation_Client_NomAndReservation_Client_Prenom(String nom, String prenom);

    @Query("""
            select new tn.esprit.autoloc.autolocapi.web.dto.ContratDto(
                c.idContrat, c.dateSignature, c.montantTotal, c.valide, c.reservation.idReservation)
            from Contrat c
            where c.reservation.dateFin between :maintenant and :limite
            """)
    List<ContratDto> findContratsArrivantAEcheance(@Param("maintenant") LocalDateTime maintenant,
                                                   @Param("limite") LocalDateTime limite);
}