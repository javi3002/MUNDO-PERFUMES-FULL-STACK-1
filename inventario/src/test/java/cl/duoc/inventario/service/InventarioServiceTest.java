package cl.duoc.inventario.service;

import cl.duoc.inventario.model.Inventario;
import cl.duoc.inventario.repository.InventarioRepository;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

public class InventarioServiceTest {

    @Mock
    private InventarioRepository inventarioRepo;

    @InjectMocks
    private InventarioService inventarioService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void consultarStock_DebeRetornarStockCorrecto() {
        Long idProducto = 1L;
        Inventario inv = new Inventario();
        inv.setIdProducto(idProducto);
        inv.setStockProducto(150);

        when(inventarioRepo.findByIdProducto(idProducto)).thenReturn(Optional.of(inv));

        Integer resultado = inventarioService.consultarStock(idProducto);

        assertEquals(150, resultado);
    }
}