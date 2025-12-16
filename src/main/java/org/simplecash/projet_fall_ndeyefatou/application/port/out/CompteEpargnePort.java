package org.simplecash.projet_fall_ndeyefatou.application.port.out;

import org.simplecash.projet_fall_ndeyefatou.domain.CompteEpargne;

import java.util.Optional;

public interface CompteEpargnePort {
    Optional<CompteEpargne> findByClientId(Long clientId);
    Optional<CompteEpargne> findById(Long id);
    CompteEpargne save(CompteEpargne compteEpargne);
}
