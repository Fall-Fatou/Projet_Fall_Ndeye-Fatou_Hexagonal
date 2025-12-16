package org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository;

import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.entity.OperationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationJpaRepository extends JpaRepository<OperationEntity, Long> {
}
