package org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository;

import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.entity.CompteEpargneEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompteEpargneJpaRepository extends JpaRepository<CompteEpargneEntity, Long> {
    Optional<CompteEpargneEntity> findByClientId(Long clientId);
}
