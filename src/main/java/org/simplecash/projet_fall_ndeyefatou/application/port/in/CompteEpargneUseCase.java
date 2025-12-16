package org.simplecash.projet_fall_ndeyefatou.application.port.in;

import org.simplecash.projet_fall_ndeyefatou.dto.CompteEpargneDto;

import java.util.Optional;

public interface CompteEpargneUseCase {
    CompteEpargneDto createCompteEpargne(Long clientId);
    Optional<CompteEpargneDto> getCompteEpargneByClientId(Long clientId);
}
