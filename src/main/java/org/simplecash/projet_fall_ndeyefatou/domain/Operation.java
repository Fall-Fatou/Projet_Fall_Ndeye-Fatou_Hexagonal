package org.simplecash.projet_fall_ndeyefatou.domain;

import org.simplecash.projet_fall_ndeyefatou.enums.OperationType;

import java.time.LocalDateTime;

public class Operation {
    private Long id;
    private Double montant;
    private LocalDateTime date;
    private OperationType type;
    private Long compteSourceId;
    private Long compteDestinationId;
    private Long epargneSourceId;
    private Long epargneDestinationId;

    public Operation() {
    }

    public Operation(Long id, Double montant, LocalDateTime date, OperationType type, 
                     Long compteSourceId, Long compteDestinationId, 
                     Long epargneSourceId, Long epargneDestinationId) {
        this.id = id;
        this.montant = montant;
        this.date = date;
        this.type = type;
        this.compteSourceId = compteSourceId;
        this.compteDestinationId = compteDestinationId;
        this.epargneSourceId = epargneSourceId;
        this.epargneDestinationId = epargneDestinationId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getMontant() {
        return montant;
    }

    public void setMontant(Double montant) {
        this.montant = montant;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public OperationType getType() {
        return type;
    }

    public void setType(OperationType type) {
        this.type = type;
    }

    public Long getCompteSourceId() {
        return compteSourceId;
    }

    public void setCompteSourceId(Long compteSourceId) {
        this.compteSourceId = compteSourceId;
    }

    public Long getCompteDestinationId() {
        return compteDestinationId;
    }

    public void setCompteDestinationId(Long compteDestinationId) {
        this.compteDestinationId = compteDestinationId;
    }

    public Long getEpargneSourceId() {
        return epargneSourceId;
    }

    public void setEpargneSourceId(Long epargneSourceId) {
        this.epargneSourceId = epargneSourceId;
    }

    public Long getEpargneDestinationId() {
        return epargneDestinationId;
    }

    public void setEpargneDestinationId(Long epargneDestinationId) {
        this.epargneDestinationId = epargneDestinationId;
    }
}
