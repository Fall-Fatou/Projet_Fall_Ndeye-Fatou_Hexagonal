package org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.adapter;

import lombok.RequiredArgsConstructor;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.entity.OperationEntity;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository.CompteCourantJpaRepository;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository.CompteEpargneJpaRepository;
import org.simplecash.projet_fall_ndeyefatou.adapters.out.persistence.repository.OperationJpaRepository;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.OperationPort;
import org.simplecash.projet_fall_ndeyefatou.domain.Operation;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OperationPersistenceAdapter implements OperationPort {

    private final OperationJpaRepository operationJpaRepository;
    private final CompteCourantJpaRepository compteCourantJpaRepository;
    private final CompteEpargneJpaRepository compteEpargneJpaRepository;

    @Override
    public Operation save(Operation operation) {
        OperationEntity entity = toEntity(operation);
        
        if (operation.getCompteSourceId() != null) {
            compteCourantJpaRepository.findById(operation.getCompteSourceId())
                    .ifPresent(entity::setCompteSource);
        }
        if (operation.getCompteDestinationId() != null) {
            compteCourantJpaRepository.findById(operation.getCompteDestinationId())
                    .ifPresent(entity::setCompteDestination);
        }
        if (operation.getEpargneSourceId() != null) {
            compteEpargneJpaRepository.findById(operation.getEpargneSourceId())
                    .ifPresent(entity::setEpargneSource);
        }
        if (operation.getEpargneDestinationId() != null) {
            compteEpargneJpaRepository.findById(operation.getEpargneDestinationId())
                    .ifPresent(entity::setEpargneDestination);
        }
        
        OperationEntity saved = operationJpaRepository.save(entity);
        return toDomain(saved);
    }

    private Operation toDomain(OperationEntity entity) {
        Operation operation = new Operation();
        operation.setId(entity.getId());
        operation.setMontant(entity.getMontant());
        operation.setDate(entity.getDate());
        operation.setType(entity.getType());
        if (entity.getCompteSource() != null) {
            operation.setCompteSourceId(entity.getCompteSource().getId());
        }
        if (entity.getCompteDestination() != null) {
            operation.setCompteDestinationId(entity.getCompteDestination().getId());
        }
        if (entity.getEpargneSource() != null) {
            operation.setEpargneSourceId(entity.getEpargneSource().getId());
        }
        if (entity.getEpargneDestination() != null) {
            operation.setEpargneDestinationId(entity.getEpargneDestination().getId());
        }
        return operation;
    }

    private OperationEntity toEntity(Operation operation) {
        OperationEntity entity = new OperationEntity();
        entity.setId(operation.getId());
        entity.setMontant(operation.getMontant());
        entity.setDate(operation.getDate());
        entity.setType(operation.getType());
        return entity;
    }
}
