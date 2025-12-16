package org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.entity.CompteEpargneEntity;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository.ClientJpaRepository;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository.CompteEpargneJpaRepository;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.CompteEpargnePort;
import org.simplecash.projet_fall_ndeyefatou.domain.CompteEpargne;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CompteEpargnePersistenceAdapter implements CompteEpargnePort {

    private final CompteEpargneJpaRepository compteEpargneJpaRepository;
    private final ClientJpaRepository clientJpaRepository;

    @Override
    public Optional<CompteEpargne> findByClientId(Long clientId) {
        return compteEpargneJpaRepository.findByClientId(clientId)
                .map(this::toDomain);
    }

    @Override
    public Optional<CompteEpargne> findById(Long id) {
        return compteEpargneJpaRepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public CompteEpargne save(CompteEpargne compteEpargne) {
        CompteEpargneEntity entity = toEntity(compteEpargne);
        if (compteEpargne.getClientId() != null) {
            clientJpaRepository.findById(compteEpargne.getClientId())
                    .ifPresent(entity::setClient);
        }
        CompteEpargneEntity saved = compteEpargneJpaRepository.save(entity);
        return toDomain(saved);
    }

    private CompteEpargne toDomain(CompteEpargneEntity entity) {
        CompteEpargne compte = new CompteEpargne();
        compte.setId(entity.getId());
        compte.setSolde(entity.getSolde());
        compte.setTaux(entity.getTaux());
        if (entity.getClient() != null) {
            compte.setClientId(entity.getClient().getId());
        }
        return compte;
    }

    private CompteEpargneEntity toEntity(CompteEpargne compte) {
        CompteEpargneEntity entity = new CompteEpargneEntity();
        entity.setId(compte.getId());
        entity.setSolde(compte.getSolde());
        entity.setTaux(compte.getTaux());
        return entity;
    }
}
