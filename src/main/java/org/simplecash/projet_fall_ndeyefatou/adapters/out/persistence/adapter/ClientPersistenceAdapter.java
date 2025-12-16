package org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.entity.ClientEntity;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository.ClientJpaRepository;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository.ConseillerJpaRepository;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.ClientPort;
import org.simplecash.projet_fall_ndeyefatou.domain.Client;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ClientPersistenceAdapter implements ClientPort {

    private final ClientJpaRepository clientJpaRepository;
    private final ConseillerJpaRepository conseillerJpaRepository;

    @Override
    public List<Client> findAll() {
        return clientJpaRepository.findAll().stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Optional<Client> findById(Long id) {
        return clientJpaRepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public Client save(Client client) {
        ClientEntity entity = toEntity(client);
        if (client.getConseillerId() != null) {
            conseillerJpaRepository.findById(client.getConseillerId())
                    .ifPresent(entity::setConseiller);
        }
        ClientEntity saved = clientJpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public void delete(Client client) {
        clientJpaRepository.findById(client.getId())
                .ifPresent(clientJpaRepository::delete);
    }

    @Override
    public int countByConseillerId(Long conseillerId) {
        return clientJpaRepository.countByConseillerId(conseillerId);
    }

    private Client toDomain(ClientEntity entity) {
        Client client = new Client();
        client.setId(entity.getId());
        client.setName(entity.getName());
        client.setSurname(entity.getSurname());
        client.setAddress(entity.getAddress());
        client.setTelephone(entity.getTelephone());
        client.setPostalCode(entity.getPostal_code());
        client.setCity(entity.getCity());
        if (entity.getConseiller() != null) {
            client.setConseillerId(entity.getConseiller().getId());
        }
        return client;
    }

    private ClientEntity toEntity(Client client) {
        ClientEntity entity = new ClientEntity();
        entity.setId(client.getId());
        entity.setName(client.getName());
        entity.setSurname(client.getSurname());
        entity.setAddress(client.getAddress());
        entity.setTelephone(client.getTelephone());
        entity.setPostal_code(client.getPostalCode());
        entity.setCity(client.getCity());
        return entity;
    }
}
