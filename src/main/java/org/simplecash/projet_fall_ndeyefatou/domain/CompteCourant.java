package org.simplecash.projet_fall_ndeyefatou.domain;

public class CompteCourant {
    private Long id;
    private Double solde;
    private Double decouvertAutorise;
    private Long clientId;

    public CompteCourant() {
    }

    public CompteCourant(Long id, Double solde, Double decouvertAutorise, Long clientId) {
        this.id = id;
        this.solde = solde;
        this.decouvertAutorise = decouvertAutorise;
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

    public Double getDecouvertAutorise() {
        return decouvertAutorise;
    }

    public void setDecouvertAutorise(Double decouvertAutorise) {
        this.decouvertAutorise = decouvertAutorise;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
}
