package org.simplecash.projet_fall_ndeyefatou.application.service;

import org.simplecash.projet_fall_ndeyefatou.application.port.in.CompteCourantUseCase;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.ClientPort;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.CompteCourantPort;
import org.simplecash.projet_fall_ndeyefatou.domain.Client;
import org.simplecash.projet_fall_ndeyefatou.domain.CompteCourant;
import org.simplecash.projet_fall_ndeyefatou.dto.CompteCourantDto;

import java.util.Optional;

public class CompteCourantService implements CompteCourantUseCase {

    private final ClientPort clientPort;
    private final CompteCourantPort compteCourantPort;

    public CompteCourantService(ClientPort clientPort, CompteCourantPort compteCourantPort) {
        this.clientPort = clientPort;
        this.compteCourantPort = compteCourantPort;
    }

    @Override
    public CompteCourantDto createCompteCourant(Long clientId) {
        Client client = clientPort.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        CompteCourant compte = new CompteCourant();
        compte.setClientId(client.getId());
        compte.setSolde(0.0);
        compte.setDecouvertAutorise(-1000.0);

        CompteCourant saved = compteCourantPort.save(compte);
        return toDto(saved);
    }

    @Override
    public Optional<CompteCourantDto> getCompteCourantByClientId(Long clientId) {
        return compteCourantPort.findByClientId(clientId)
                .map(this::toDto);
    }

    private CompteCourantDto toDto(CompteCourant compte) {
        return new CompteCourantDto(
                compte.getId(),
                compte.getSolde(),
                compte.getDecouvertAutorise(),
                compte.getClientId()
        );
    }
}
