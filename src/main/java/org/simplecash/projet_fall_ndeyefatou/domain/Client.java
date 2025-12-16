package org.simplecash.projet_fall_ndeyefatou.domain;

public class Client {
    private Long id;
    private String name;
    private String surname;
    private String address;
    private String telephone;
    private String postalCode;
    private String city;
    private Long conseillerId;

    public Client() {
    }

    public Client(Long id, String name, String surname, String address, String telephone, String postalCode, String city, Long conseillerId) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.telephone = telephone;
        this.postalCode = postalCode;
        this.city = city;
        this.conseillerId = conseillerId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Long getConseillerId() {
        return conseillerId;
    }

    public void setConseillerId(Long conseillerId) {
        this.conseillerId = conseillerId;
    }
}
