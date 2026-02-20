package com.logistica.logistica.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "envio_terrestre")
public class EnvioTerrestre extends Envio {
    @Column(name = "bodega_entrega", nullable = false, length = 6)
    private String bodegaEntrega;

    @Column(name = "placa_vehiculo", nullable = false, length = 6)
    private String placaVehiculo;


    public String getBodegaEntrega() {
        return bodegaEntrega;
    }

    public void setBodegaEntrega(String bodegaEntrega) {
        this.bodegaEntrega = bodegaEntrega;
    }

    public String getPlacaVehiculo() {
        return placaVehiculo;
    }

    public void setPlacaVehiculo(String placaVehiculo) {
        this.placaVehiculo = placaVehiculo;
    }
}
