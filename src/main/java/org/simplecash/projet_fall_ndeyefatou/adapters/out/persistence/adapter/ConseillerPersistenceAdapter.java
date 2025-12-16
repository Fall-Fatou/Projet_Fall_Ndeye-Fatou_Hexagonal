package org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.entity.ConseillerEntity;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository.ConseillerJpaRepository;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.ConseillerPort;
import org.simplecash.projet_fall_ndeyefatou.domain.Conseiller;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ConseillerPersistenceAdapter implements ConseillerPort {

    private final ConseillerJpaRepository conseillerJpaRepository;

    @Override
    public List<Conseiller> findAll() {
        return conseillerJpaRepository.findAll().stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Optional<Conseiller> findById(Long id) {
        return conseillerJpaRepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public Conseiller save(Conseiller conseiller) {
        ConseillerEntity entity = toEntity(conseiller);
        ConseillerEntity saved = conseillerJpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public void delete(Conseiller conseiller) {
        conseillerJpaRepository.findById(conseiller.getId())
                .ifPresent(conseillerJpaRepository::delete);
    }

    private Conseiller toDomain(ConseillerEntity entity) {
        Conseiller conseiller = new Conseiller();
        conseiller.setId(entity.getId());
        conseiller.setName(entity.getName());
        conseiller.setEmail(entity.getEmail());
        conseiller.setTelephone(entity.getTelephone());
        return conseiller;
    }

    private ConseillerEntity toEntity(Conseiller conseiller) {
        ConseillerEntity entity = new ConseillerEntity();
        entity.setId(conseiller.getId());
        entity.setName(conseiller.getName());
        entity.setEmail(conseiller.getEmail());
        entity.setTelephone(conseiller.getTelephone());
        return entity;
    }
}
