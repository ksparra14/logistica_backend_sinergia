package com.logistica.logistica;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.logistica.logistica.controller.ClienteController;
import com.logistica.logistica.entity.Cliente;
import com.logistica.logistica.repository.ClienteRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import java.util.*;

class ClienteControllerTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteController clienteController;

    private Cliente cliente;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cliente = new Cliente();
        cliente.setId(1L);
        cliente.setNombre("Juan Perez");
        cliente.setNumeroDocumento("123456");
        cliente.setTipoDocumento("CC");
        cliente.setEmail("juan@example.com");
        cliente.setTelefono("3001234567");
    }

    @Test
    void createCliente_debeGuardarCliente() {
        when(clienteRepository.save(cliente)).thenReturn(cliente);

        Cliente resultado = clienteController.create(cliente);

        assertEquals("Juan Perez", resultado.getNombre());
        verify(clienteRepository, times(1)).save(cliente);
    }

    @Test
    void listarClientes_debeRetornarLista() {
        List<Cliente> clientes = List.of(cliente);
        when(clienteRepository.findAll()).thenReturn(clientes);

        List<Cliente> resultado = clienteController.listar();

        assertEquals(1, resultado.size());
        assertEquals("Juan Perez", resultado.get(0).getNombre());
    }

    @Test
    void deleteCliente_debeEliminarCliente() {
        doNothing().when(clienteRepository).deleteById(1L);

        clienteController.delete(1L);

        verify(clienteRepository, times(1)).deleteById(1L);
    }

    @Test
    void updateCliente_debeActualizarClienteExistente() {
        Cliente updated = new Cliente();
        updated.setNombre("Pedro Gómez");
        updated.setNumeroDocumento("654321");
        updated.setTipoDocumento("CC");
        updated.setEmail("pedro@example.com");
        updated.setTelefono("3007654321");

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));
        when(clienteRepository.save(any(Cliente.class))).thenReturn(updated);

        Cliente resultado = clienteController.update(1L, updated);

        assertEquals("Pedro Gómez", resultado.getNombre());
        verify(clienteRepository, times(1)).save(cliente);
    }

    @Test
    void updateCliente_noExistente_debeLanzarException() {
        when(clienteRepository.findById(2L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            clienteController.update(2L, cliente);
        });

        assertEquals("Cliente no encontrado", ex.getMessage());
    }
}