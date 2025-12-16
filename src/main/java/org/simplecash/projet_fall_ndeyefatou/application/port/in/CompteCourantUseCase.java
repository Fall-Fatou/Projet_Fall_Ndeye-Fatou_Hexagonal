package org.simplecash.projet_fall_ndeyefatou.application.port.in;

import org.simplecash.projet_fall_ndeyefatou.dto.CompteCourantDto;

import java.util.Optional;

public interface CompteCourantUseCase {
    CompteCourantDto createCompteCourant(Long clientId);
    Optional<CompteCourantDto> getCompteCourantByClientId(Long clientId);
}
