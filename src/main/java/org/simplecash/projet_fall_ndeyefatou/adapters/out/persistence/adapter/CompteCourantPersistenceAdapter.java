package org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.entity.CompteCourantEntity;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository.ClientJpaRepository;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository.CompteCourantJpaRepository;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.CompteCourantPort;
import org.simplecash.projet_fall_ndeyefatou.domain.CompteCourant;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CompteCourantPersistenceAdapter implements CompteCourantPort {

    private final CompteCourantJpaRepository compteCourantJpaRepository;
    private final ClientJpaRepository clientJpaRepository;

    @Override
    public Optional<CompteCourant> findByClientId(Long clientId) {
        return compteCourantJpaRepository.findByClientId(clientId)
                .map(this::toDomain);
    }

    @Override
    public Optional<CompteCourant> findById(Long id) {
        return compteCourantJpaRepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public CompteCourant save(CompteCourant compteCourant) {
        CompteCourantEntity entity = toEntity(compteCourant);
        if (compteCourant.getClientId() != null) {
            clientJpaRepository.findById(compteCourant.getClientId())
                    .ifPresent(entity::setClient);
        }
        CompteCourantEntity saved = compteCourantJpaRepository.save(entity);
        return toDomain(saved);
    }

    private CompteCourant toDomain(CompteCourantEntity entity) {
        CompteCourant compte = new CompteCourant();
        compte.setId(entity.getId());
        compte.setSolde(entity.getSolde());
        compte.setDecouvertAutorise(entity.getDecouvertAutorise());
        if (entity.getClient() != null) {
            compte.setClientId(entity.getClient().getId());
        }
        return compte;
    }

    private CompteCourantEntity toEntity(CompteCourant compte) {
        CompteCourantEntity entity = new CompteCourantEntity();
        entity.setId(compte.getId());
        entity.setSolde(compte.getSolde());
        entity.setDecouvertAutorise(compte.getDecouvertAutorise());
        return entity;
    }
}
