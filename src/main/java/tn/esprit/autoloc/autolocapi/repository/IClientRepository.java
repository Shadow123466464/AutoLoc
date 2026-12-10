package tn.esprit.autoloc.autolocapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.web.dto.ClientReservationCountDto;
import java.util.Optional;
import java.util.List;

public interface IClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByNomAndPrenom(String nom, String prenom);

    @Query("""
            select new tn.esprit.autoloc.autolocapi.web.dto.ClientReservationCountDto(
                c.idClient, c.nom, c.prenom, count(r.idReservation))
            from Client c
            join c.reservations r
            group by c.idClient, c.nom, c.prenom
            order by count(r.idReservation) desc
            """)
    List<ClientReservationCountDto> findClientsParNombreReservations(Pageable pageable);
}