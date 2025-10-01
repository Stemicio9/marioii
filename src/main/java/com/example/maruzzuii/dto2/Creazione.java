package com.example.maruzzuii.dto2;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.io.Serializable;

@Entity
public class Creazione implements Serializable {
    public double valore;
    public int ide;
    private boolean annotazione = false;
    @Id
    private Long id;

    public Creazione(){}

    public Creazione(double x)
    {
        this.valore = x ;
        this.ide = 0;
        if(x < 0.0)
            this.ide = 1;

    }



    public double getValore() {
        return valore;
    }

    public void setValore(double valore) {
        this.valore = valore;
    }

    public int getIde() {
        return ide;
    }

    public void setIde(int ide) {
        this.ide = ide;
    }

    public boolean isAnnotazione() {
        return annotazione;
    }

    public void setAnnotazione() {
        this.annotazione = true;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}
