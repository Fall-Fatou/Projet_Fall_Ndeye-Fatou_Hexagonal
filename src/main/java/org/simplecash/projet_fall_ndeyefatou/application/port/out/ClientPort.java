package org.simplecash.projet_fall_ndeyefatou.application.port.out;

import org.simplecash.projet_fall_ndeyefatou.domain.Client;

import java.util.List;
import java.util.Optional;

public interface ClientPort {
    List<Client> findAll();
    Optional<Client> findById(Long id);
    Client save(Client client);
    void delete(Client client);
    int countByConseillerId(Long conseillerId);
}
