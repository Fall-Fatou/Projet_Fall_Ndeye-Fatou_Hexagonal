package org.simplecash.projet_fall_ndeyefatou.application.service;

import org.simplecash.projet_fall_ndeyefatou.application.port.in.ClientUseCase;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.ClientPort;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.CompteCourantPort;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.CompteEpargnePort;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.ConseillerPort;
import org.simplecash.projet_fall_ndeyefatou.domain.Client;
import org.simplecash.projet_fall_ndeyefatou.domain.CompteCourant;
import org.simplecash.projet_fall_ndeyefatou.domain.CompteEpargne;
import org.simplecash.projet_fall_ndeyefatou.domain.Conseiller;
import org.simplecash.projet_fall_ndeyefatou.dto.ClientCreateDto;
import org.simplecash.projet_fall_ndeyefatou.dto.ClientDto;
import org.simplecash.projet_fall_ndeyefatou.dto.ClientUpdateDto;

import java.util.List;
import java.util.Optional;

public class ClientService implements ClientUseCase {

    private final ClientPort clientPort;
    private final ConseillerPort conseillerPort;
    private final CompteCourantPort compteCourantPort;
    private final CompteEpargnePort compteEpargnePort;

    public ClientService(ClientPort clientPort, ConseillerPort conseillerPort, 
                        CompteCourantPort compteCourantPort, CompteEpargnePort compteEpargnePort) {
        this.clientPort = clientPort;
        this.conseillerPort = conseillerPort;
        this.compteCourantPort = compteCourantPort;
        this.compteEpargnePort = compteEpargnePort;
    }

    @Override
    public List<ClientDto> getAllClients() {
        List<Client> clients = clientPort.findAll();
        return clients.stream()
                .map(this::toClientDto)
                .toList();
    }

    @Override
    public Optional<ClientDto> getClientById(Long id) {
        return clientPort.findById(id)
                .map(this::toClientDto);
    }

    @Override
    public ClientDto createClient(ClientCreateDto dto) {
        Conseiller conseiller = conseillerPort.findById(dto.conseillerId())
                .orElseThrow(() -> new RuntimeException("Conseiller not found"));
        
        int count = clientPort.countByConseillerId(conseiller.getId());
        if (count >= 10) {
            throw new RuntimeException("Conseiller already has 10 clients.");
        }

        Client client = new Client();
        client.setName(dto.name());
        client.setSurname(dto.surname());
        client.setAddress(dto.address());
        client.setTelephone(dto.telephone());
        client.setPostalCode(dto.postal_code());
        client.setCity(dto.city());
        client.setConseillerId(conseiller.getId());

        Client saved = clientPort.save(client);

        // Créer le compte courant
        CompteCourant compteCourant = new CompteCourant();
        compteCourant.setClientId(saved.getId());
        compteCourant.setSolde(0.0);
        compteCourant.setDecouvertAutorise(-1000.0);
        compteCourantPort.save(compteCourant);

        return toClientDto(saved);
    }

    @Override
    public ClientDto updateClient(Long id, ClientUpdateDto dto) {
        Client client = clientPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        if (dto.name() != null) client.setName(dto.name());
        if (dto.surname() != null) client.setSurname(dto.surname());
        if (dto.address() != null) client.setAddress(dto.address());
        if (dto.telephone() != null) client.setTelephone(dto.telephone());
        if (dto.postal_code() != null) client.setPostalCode(dto.postal_code());
        if (dto.city() != null) client.setCity(dto.city());

        Client updated = clientPort.save(client);
        return toClientDto(updated);
    }

    @Override
    public void deleteClient(Long id) {
        Client client = clientPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        CompteCourant compteCourant = compteCourantPort.findByClientId(id)
                .orElseThrow(() -> new RuntimeException("Client has no current account"));

        if (compteCourant.getSolde() != 0.0) {
            throw new RuntimeException("Cannot delete client: current account balance must be 0€");
        }

        Optional<CompteEpargne> compteEpargneOpt = compteEpargnePort.findByClientId(id);
        if (compteEpargneOpt.isPresent()) {
            CompteEpargne compteEpargne = compteEpargneOpt.get();
            if (compteEpargne.getSolde() != 0.0) {
                throw new RuntimeException("Cannot delete client: savings account balance must be 0€");
            }
        }

        clientPort.delete(client);
    }

    private ClientDto toClientDto(Client client) {
        return new ClientDto(
                client.getId(),
                client.getName(),
                client.getSurname(),
                client.getAddress(),
                client.getTelephone(),
                client.getPostalCode(),
                client.getCity(),
                client.getConseillerId()
        );
    }
}
