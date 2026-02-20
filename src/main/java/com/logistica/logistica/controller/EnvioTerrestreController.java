package com.logistica.logistica.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.logistica.logistica.entity.EnvioTerrestre;
import com.logistica.logistica.repository.EnvioTerrestreRepository;

@RestController
@RequestMapping("/envios/terrestre")
@CrossOrigin(origins = "http://localhost:4200")
public class EnvioTerrestreController {

    private final EnvioTerrestreRepository repository;

    public EnvioTerrestreController(EnvioTerrestreRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public EnvioTerrestre crear(@RequestBody EnvioTerrestre envio) {

        if (envio.getCantidad() > 10) {
            double descuento = envio.getPrecioNormal().doubleValue() * 0.05;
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
    public List<EnvioTerrestre> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public EnvioTerrestre buscarPorId(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Envío no encontrado"));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        repository.deleteById(id);
    }

    @PutMapping("/{id}")
    public EnvioTerrestre actualizar(@PathVariable Long id,
                                     @RequestBody EnvioTerrestre envioActualizado) {

        EnvioTerrestre envioExistente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Envío no encontrado"));

        envioExistente.setTipoProducto(envioActualizado.getTipoProducto());
        envioExistente.setCantidad(envioActualizado.getCantidad());
        envioExistente.setFechaRegistro(envioActualizado.getFechaRegistro());
        envioExistente.setFechaEntrega(envioActualizado.getFechaEntrega());
        envioExistente.setPrecioNormal(envioActualizado.getPrecioNormal());
        envioExistente.setNumeroGuia(envioActualizado.getNumeroGuia());
        envioExistente.setCliente(envioActualizado.getCliente());

        if (envioActualizado.getCantidad() > 10) {
            double descuento = envioActualizado.getPrecioNormal().doubleValue() * 0.05;
            envioExistente.setPrecioConDescuento(
                    envioActualizado.getPrecioNormal().subtract(
                            java.math.BigDecimal.valueOf(descuento)
                    )
            );
        } else {
            envioExistente.setPrecioConDescuento(envioActualizado.getPrecioNormal());
        }

        envioExistente.setBodegaEntrega(envioActualizado.getBodegaEntrega());
        envioExistente.setPlacaVehiculo(envioActualizado.getPlacaVehiculo());

        return repository.save(envioExistente);
    }
}
