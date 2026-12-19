package com.fleet;

import javax.persistence.*;

@Entity
@Table(name = "vessels")
public class Vessel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "flag_code", nullable = false, length = 10)
    private String flagCode;

    @Column(name = "imo_number", nullable = false, unique = true)
    private String imoNumber;

    public Vessel() {
    }

    public Vessel(String name, String flagCode, String imoNumber) {
        this.name = name;
        this.flagCode = flagCode;
        this.imoNumber = imoNumber;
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

    public String getFlagCode() {
        return flagCode;
    }

    public void setFlagCode(String flagCode) {
        this.flagCode = flagCode;
    }

    public String getImoNumber() {
        return imoNumber;
    }

    public void setImoNumber(String imoNumber) {
        this.imoNumber = imoNumber;
    }
}
