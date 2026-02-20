package com.logistica.logistica.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.logistica.logistica.entity.EnvioMaritimo;
import com.logistica.logistica.repository.EnvioMaritimoRepository;

@RestController
@RequestMapping("/envios/maritimo")
@CrossOrigin(origins = "http://localhost:4200")
public class EnvioMaritimoController {

    private final EnvioMaritimoRepository repository;

    public EnvioMaritimoController(EnvioMaritimoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public EnvioMaritimo crear(@RequestBody EnvioMaritimo envio) {

        if (envio.getCantidad() > 10) {
            double descuento = envio.getPrecioNormal().doubleValue() * 0.03;
            envio.setPrecioConDescuento(
                    envio.getPrecioNormal().subtract(
                            java.math.BigDecimal.valueOf(descuento)
                    )
            );
        } else {
            envio.setPrecioConDescuento(envio.getPrecioNormal());
        }

        return repository.save(envio);
    }

    @GetMapping
    public List<EnvioMaritimo> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public EnvioMaritimo buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Envío no encontrado"));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @PutMapping("/{id}")
    public EnvioMaritimo actualizar(@PathVariable Long id,
                                    @RequestBody EnvioMaritimo envioActualizado) {

        EnvioMaritimo envioExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Envío no encontrado"));

        envioExistente.setTipoProducto(envioActualizado.getTipoProducto());
        envioExistente.setCantidad(envioActualizado.getCantidad());
        envioExistente.setFechaRegistro(envioActualizado.getFechaRegistro());
        envioExistente.setFechaEntrega(envioActualizado.getFechaEntrega());
        envioExistente.setPrecioNormal(envioActualizado.getPrecioNormal());
        envioExistente.setNumeroGuia(envioActualizado.getNumeroGuia());
        envioExistente.setCliente(envioActualizado.getCliente());

        if (envioActualizado.getCantidad() > 10) {
            double descuento = envioActualizado.getPrecioNormal().doubleValue() * 0.03;
            envioExistente.setPrecioConDescuento(
                    envioActualizado.getPrecioNormal().subtract(
                            java.math.BigDecimal.valueOf(descuento)
                    )
            );
        } else {
            envioExistente.setPrecioConDescuento(envioActualizado.getPrecioNormal());
        }

        envioExistente.setPuertoEntrega(envioActualizado.getPuertoEntrega());
        envioExistente.setNumeroFlota(envioActualizado.getNumeroFlota());

        return repository.save(envioExistente);
    }
}
