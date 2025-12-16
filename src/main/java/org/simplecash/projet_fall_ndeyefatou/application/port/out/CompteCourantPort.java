package org.simplecash.projet_fall_ndeyefatou.application.port.out;

import org.simplecash.projet_fall_ndeyefatou.domain.CompteCourant;

import java.util.Optional;

public interface CompteCourantPort {
    Optional<CompteCourant> findByClientId(Long clientId);
    Optional<CompteCourant> findById(Long id);
    CompteCourant save(CompteCourant compteCourant);
}
