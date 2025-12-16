package org.simplecash.projet_fall_ndeyefatou.application.service;

import org.simplecash.projet_fall_ndeyefatou.application.port.in.OperationUseCase;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.CompteCourantPort;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.CompteEpargnePort;
import org.simplecash.projet_fall_ndeyefatou.application.port.out.OperationPort;
import org.simplecash.projet_fall_ndeyefatou.domain.CompteCourant;
import org.simplecash.projet_fall_ndeyefatou.domain.CompteEpargne;
import org.simplecash.projet_fall_ndeyefatou.domain.Operation;
import org.simplecash.projet_fall_ndeyefatou.dto.OperationDto;
import org.simplecash.projet_fall_ndeyefatou.enums.OperationType;

import java.time.LocalDateTime;

public class OperationService implements OperationUseCase {

    private final CompteCourantPort compteCourantPort;
    private final CompteEpargnePort compteEpargnePort;
    private final OperationPort operationPort;

    public OperationService(CompteCourantPort compteCourantPort, 
                           CompteEpargnePort compteEpargnePort, 
                           OperationPort operationPort) {
        this.compteCourantPort = compteCourantPort;
        this.compteEpargnePort = compteEpargnePort;
        this.operationPort = operationPort;
    }

    @Override
    public OperationDto depot(Long compteId, Double montant) {
        if (montant == null || montant <= 0) {
            throw new RuntimeException("Le montant doit être supérieur à 0");
        }

        CompteCourant cc = compteCourantPort.findById(compteId)
                .orElseThrow(() -> new RuntimeException("Compte courant introuvable"));

        cc.setSolde(cc.getSolde() + montant);
        compteCourantPort.save(cc);

        Operation op = new Operation();
        op.setMontant(montant);
        op.setDate(LocalDateTime.now());
        op.setType(OperationType.DEPOT);
        op.setCompteDestinationId(cc.getId());

        Operation saved = operationPort.save(op);
        return toDto(saved);
    }

    @Override
    public OperationDto retrait(Long compteId, Double montant) {
        if (montant == null || montant <= 0) {
            throw new RuntimeException("Le montant doit être supérieur à 0");
        }

        CompteCourant cc = compteCourantPort.findById(compteId)
                .orElseThrow(() -> new RuntimeException("Compte courant introuvable"));

        if (cc.getSolde() - montant < cc.getDecouvertAutorise()) {
            throw new RuntimeException("Solde insuffisant pour le retrait");
        }

        cc.setSolde(cc.getSolde() - montant);
        compteCourantPort.save(cc);

        Operation op = new Operation();
        op.setMontant(montant);
        op.setDate(LocalDateTime.now());
        op.setType(OperationType.RETRAIT);
        op.setCompteSourceId(cc.getId());

        Operation saved = operationPort.save(op);
        return toDto(saved);
    }

    @Override
    public OperationDto virement(Long compteSourceId, Long compteDestId, Double montant) {
        if (montant == null || montant <= 0) {
            throw new RuntimeException("Le montant doit être supérieur à 0");
        }

        if (compteSourceId.equals(compteDestId)) {
            throw new RuntimeException("Impossible d'effectuer un virement vers le même compte");
        }

        CompteCourant source = compteCourantPort.findById(compteSourceId)
                .orElseThrow(() -> new RuntimeException("Compte source introuvable"));

        CompteCourant dest = compteCourantPort.findById(compteDestId)
                .orElseThrow(() -> new RuntimeException("Compte destination introuvable"));

        if (source.getSolde() - montant < source.getDecouvertAutorise()) {
            throw new RuntimeException("Solde insuffisant pour le virement");
        }

        source.setSolde(source.getSolde() - montant);
        dest.setSolde(dest.getSolde() + montant);

        compteCourantPort.save(source);
        compteCourantPort.save(dest);

        Operation op = new Operation();
        op.setMontant(montant);
        op.setDate(LocalDateTime.now());
        op.setType(OperationType.VIREMENT_CC);
        op.setCompteSourceId(source.getId());
        op.setCompteDestinationId(dest.getId());

        Operation saved = operationPort.save(op);
        return toDto(saved);
    }

    public OperationDto transfertCCversCE(Long compteCourantId, Long compteEpargneId, Double montant) {
        if (montant == null || montant <= 0) {
            throw new RuntimeException("Le montant doit être supérieur à 0");
        }

        CompteCourant cc = compteCourantPort.findById(compteCourantId)
                .orElseThrow(() -> new RuntimeException("Compte courant introuvable"));

        CompteEpargne ce = compteEpargnePort.findById(compteEpargneId)
                .orElseThrow(() -> new RuntimeException("Compte épargne introuvable"));

        if (cc.getSolde() - montant < cc.getDecouvertAutorise()) {
            throw new RuntimeException("Solde insuffisant pour transfert CC → CE");
        }

        cc.setSolde(cc.getSolde() - montant);
        ce.setSolde(ce.getSolde() + montant);

        compteCourantPort.save(cc);
        compteEpargnePort.save(ce);

        Operation op = new Operation();
        op.setMontant(montant);
        op.setDate(LocalDateTime.now());
        op.setType(OperationType.TRANSFERT_CC_TO_CE);
        op.setCompteSourceId(cc.getId());
        op.setEpargneDestinationId(ce.getId());

        Operation saved = operationPort.save(op);
        return toDto(saved);
    }

    public OperationDto transfertCEversCC(Long compteEpargneId, Long compteCourantId, Double montant) {
        if (montant == null || montant <= 0) {
            throw new RuntimeException("Le montant doit être supérieur à 0");
        }

        CompteEpargne ce = compteEpargnePort.findById(compteEpargneId)
                .orElseThrow(() -> new RuntimeException("Compte épargne introuvable"));

        CompteCourant cc = compteCourantPort.findById(compteCourantId)
                .orElseThrow(() -> new RuntimeException("Compte courant introuvable"));

        if (ce.getSolde() < montant) {
            throw new RuntimeException("Solde insuffisant sur le compte épargne");
        }

        ce.setSolde(ce.getSolde() - montant);
        cc.setSolde(cc.getSolde() + montant);

        compteEpargnePort.save(ce);
        compteCourantPort.save(cc);

        Operation op = new Operation();
        op.setMontant(montant);
        op.setDate(LocalDateTime.now());
        op.setType(OperationType.TRANSFERT_CE_TO_CC);
        op.setEpargneSourceId(ce.getId());
        op.setCompteDestinationId(cc.getId());

        Operation saved = operationPort.save(op);
        return toDto(saved);
    }

    private OperationDto toDto(Operation op) {
        return new OperationDto(
                op.getId(),
                op.getMontant(),
                op.getDate(),
                op.getType(),
                op.getCompteSourceId(),
                op.getCompteDestinationId(),
                op.getEpargneSourceId(),
                op.getEpargneDestinationId()
        );
    }
}
