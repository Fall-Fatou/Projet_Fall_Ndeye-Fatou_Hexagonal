package org.simplecash.projet_fall_ndeyefatou.application.port.out;

import org.simplecash.projet_fall_ndeyefatou.domain.Conseiller;

import java.util.List;
import java.util.Optional;

public interface ConseillerPort {
    List<Conseiller> findAll();
    Optional<Conseiller> findById(Long id);
    Conseiller save(Conseiller conseiller);
    void delete(Conseiller conseiller);
}
