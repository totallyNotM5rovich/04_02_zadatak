package org.example.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @ManyToMany
    @JoinTable(name = "company_contract", joinColumns = @JoinColumn(name = "company_id"), inverseJoinColumns = @JoinColumn(name = "contract_id"))
    private Set<Contract> ugovori = new HashSet<>();

    public Company() {
    }

    public Company(String name) {
        this.name = name;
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

    public Set<Contract> getUgovori() {
        return ugovori;
    }

    public void setUgovori(Set<Contract> ugovori) {
        this.ugovori = ugovori;
    }
}
