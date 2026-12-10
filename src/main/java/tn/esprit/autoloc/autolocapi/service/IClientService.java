package tn.esprit.autoloc.autolocapi.service;

import tn.esprit.autoloc.autolocapi.domain.Client;
import tn.esprit.autoloc.autolocapi.web.dto.ClientReservationCountDto;
import java.util.List;

public interface IClientService {
    Client addClient(Client client);
    Client updateClient(Client client);
    Client retrieveClient(Long idClient);
    List<Client> retrieveAllClients();
    void removeClient(Long idClient);
    List<ClientReservationCountDto> topClientsParReservations();
}