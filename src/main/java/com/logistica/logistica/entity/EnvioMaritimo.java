package com.logistica.logistica.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="envio_maritimo")
public class EnvioMaritimo extends Envio {
    @Column(name = "puerto_entrega", nullable = false)
    private String puertoEntrega;

    @Column(name = "numero_flota", nullable = false, length = 8)
    private String numeroFlota;


    public String getPuertoEntrega() {
        return puertoEntrega;
    }

    public void setPuertoEntrega(String puertoEntrega) {
        this.puertoEntrega = puertoEntrega;
    }

    public String getNumeroFlota() {
        return numeroFlota;
    }

    public void setNumeroFlota(String numeroFlota) {
        this.numeroFlota = numeroFlota;
    }
}
