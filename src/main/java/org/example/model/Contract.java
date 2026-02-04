package org.example.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Contract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate datumSklapanjaUgovora;
    private Integer trajanje;
    private BigDecimal placa;

    @ManyToMany(mappedBy = "ugovori")
    private Set<Person> zaposlenici = new HashSet<>();

    @ManyToMany(mappedBy = "ugovori")
    private Set<Company> poslodavci = new HashSet<>();

    public Contract() {
    }

    public Contract(LocalDate datumSklapanjaUgovora, Integer trajanje, BigDecimal placa) {
        this.datumSklapanjaUgovora = datumSklapanjaUgovora;
        this.trajanje = trajanje;
        this.placa = placa;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDatumSklapanjaUgovora() {
        return datumSklapanjaUgovora;
    }

    public void setDatumSklapanjaUgovora(LocalDate datumSklapanjaUgovora) {
        this.datumSklapanjaUgovora = datumSklapanjaUgovora;
    }

    public Integer getTrajanje() {
        return trajanje;
    }

    public void setTrajanje(Integer trajanje) {
        this.trajanje = trajanje;
    }

    public BigDecimal getPlaca() {
        return placa;
    }

    public void setPlaca(BigDecimal placa) {
        this.placa = placa;
    }

    public Set<Person> getZaposlenici() {
        return zaposlenici;
    }

    public void setZaposlenici(Set<Person> zaposlenici) {
        this.zaposlenici = zaposlenici;
    }

    public Set<Company> getPoslodavci() {
        return poslodavci;
    }

    public void setPoslodavci(Set<Company> poslodavci) {
        this.poslodavci = poslodavci;
    }

    public void personContractConnection(Person osoba) {
        zaposlenici.add(osoba);
        osoba.getUgovori().add(this);
    }

    public void companyContractConnection(Company tvrtka) {
        poslodavci.add(tvrtka);
        tvrtka.getUgovori().add(this);
    }

    public void personContractRemoveConnection(Person osoba) {
        zaposlenici.remove(osoba);
        osoba.getUgovori().remove(this);
    }

    public void companyContractRemoveConnection(Company tvrtka) {
        poslodavci.remove(tvrtka);
        tvrtka.getUgovori().remove(this);
    }
}
