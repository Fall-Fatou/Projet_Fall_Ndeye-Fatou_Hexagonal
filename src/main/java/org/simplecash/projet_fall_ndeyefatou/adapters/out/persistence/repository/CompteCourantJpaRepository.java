package org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository;

import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.entity.CompteCourantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CompteCourantJpaRepository extends JpaRepository<CompteCourantEntity, Long> {
    Optional<CompteCourantEntity> findByClientId(Long clientId);
}
