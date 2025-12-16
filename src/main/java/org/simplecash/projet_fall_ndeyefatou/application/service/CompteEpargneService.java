package org.simplecash.projet_fall_ndeyefatou.application.service;

import org.simplecash.projet_fall_ndeyefatou.application.port.in.CompteEpargneUseCase;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.ClientPort;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.CompteEpargnePort;
import org.simplecash.projet_fall_ndeyefatou.domain.Client;
import org.simplecash.projet_fall_ndeyefatou.domain.CompteEpargne;
import org.simplecash.projet_fall_ndeyefatou.dto.CompteEpargneDto;

import java.util.Optional;

public class CompteEpargneService implements CompteEpargneUseCase {

    private final ClientPort clientPort;
    private final CompteEpargnePort compteEpargnePort;

    public CompteEpargneService(ClientPort clientPort, CompteEpargnePort compteEpargnePort) {
        this.clientPort = clientPort;
        this.compteEpargnePort = compteEpargnePort;
    }

    @Override
    public CompteEpargneDto createCompteEpargne(Long clientId) {
        Client client = clientPort.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        compteEpargnePort.findByClientId(clientId)
                .ifPresent(c -> { throw new RuntimeException("Client already has a savings account"); });

        CompteEpargne compte = new CompteEpargne();
        compte.setClientId(client.getId());
        compte.setSolde(0.0);
        compte.setTaux(0.03);

        CompteEpargne saved = compteEpargnePort.save(compte);
        return toDto(saved);
    }

    @Override
    public Optional<CompteEpargneDto> getCompteEpargneByClientId(Long clientId) {
        return compteEpargnePort.findByClientId(clientId)
                .map(this::toDto);
    }

    private CompteEpargneDto toDto(CompteEpargne compte) {
        return new CompteEpargneDto(
                compte.getId(),
                compte.getSolde(),
                compte.getTaux(),
                compte.getClientId()
        );
    }
}
