package com.logistica.logistica;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.logistica.logistica.controller.EnvioMaritimoController;
import com.logistica.logistica.entity.EnvioMaritimo;
import com.logistica.logistica.repository.EnvioMaritimoRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.math.BigDecimal;
import java.util.*;


public class EnvioMaritimoControllerTest {

    @Mock
    private EnvioMaritimoRepository repository;

    @InjectMocks
    private EnvioMaritimoController controller;

    private EnvioMaritimo envio;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        envio = new EnvioMaritimo();
        envio.setCantidad(12);
        envio.setPrecioNormal(new BigDecimal("100.00"));
    }

    @Test
    void crearEnvio_aplicaDescuento() {
        when(repository.save(envio)).thenReturn(envio);

        EnvioMaritimo resultado = controller.crear(envio);

        assertEquals(new BigDecimal("97.00"), resultado.getPrecioConDescuento());
        verify(repository, times(1)).save(envio);
    }

    @Test
    void crearEnvio_cantidadMenorNoAplicaDescuento() {
        envio.setCantidad(5);
        when(repository.save(envio)).thenReturn(envio);

        EnvioMaritimo resultado = controller.crear(envio);

        assertEquals(new BigDecimal("100.00"), resultado.getPrecioConDescuento());
    }

    @Test
    void listarEnvios_debeRetornarLista() {
        List<EnvioMaritimo> lista = List.of(envio);
        when(repository.findAll()).thenReturn(lista);

        List<EnvioMaritimo> resultado = controller.listar();

        assertEquals(1, resultado.size());
        assertEquals(envio, resultado.get(0));
    }

    @Test
    void buscarPorId_existe() {
        when(repository.findById(1L)).thenReturn(Optional.of(envio));

        EnvioMaritimo resultado = controller.buscarPorId(1L);

        assertEquals(envio, resultado);
    }

    @Test
    void buscarPorId_noExiste() {
        when(repository.findById(2L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            controller.buscarPorId(2L);
        });

        assertEquals("Envío no encontrado", ex.getMessage());
    }

    @Test
    void actualizarEnvio_aplicaDescuento() {
        EnvioMaritimo actualizado = new EnvioMaritimo();
        actualizado.setCantidad(15);
        actualizado.setPrecioNormal(new BigDecimal("200.00"));

        when(repository.findById(1L)).thenReturn(Optional.of(envio));
        when(repository.save(any(EnvioMaritimo.class))).thenReturn(envio);

        EnvioMaritimo resultado = controller.actualizar(1L, actualizado);

        assertEquals(new BigDecimal("194.00"), resultado.getPrecioConDescuento());
        verify(repository, times(1)).save(envio);
    }

    @Test
    void eliminarEnvio_debeLlamarDelete() {
        doNothing().when(repository).deleteById(1L);

        controller.eliminar(1L);

        verify(repository, times(1)).deleteById(1L);
    }
}
