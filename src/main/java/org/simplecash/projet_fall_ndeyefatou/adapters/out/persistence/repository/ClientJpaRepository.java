package org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository;

import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientJpaRepository extends JpaRepository<ClientEntity, Long> {
    int countByConseillerId(Long conseillerId);
}
