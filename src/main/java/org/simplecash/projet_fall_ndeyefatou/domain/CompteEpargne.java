package org.simplecash.projet_fall_ndeyefatou.domain;

public class CompteEpargne {
    private Long id;
    private Double solde;
    private Double taux;
    private Long clientId;

    public CompteEpargne() {
    }

    public CompteEpargne(Long id, Double solde, Double taux, Long clientId) {
        this.id = id;
        this.solde = solde;
        this.taux = taux;
        this.clientId = clientId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getSolde() {
        return solde;
    }

    public void setSolde(Double solde) {
        this.solde = solde;
    }

    public Double getTaux() {
        return taux;
    }

    public void setTaux(Double taux) {
        this.taux = taux;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
}
