package cl.duoc.inventario.controller;

import cl.duoc.inventario.client.AuthClient;
import cl.duoc.inventario.dto.MovimientoRequestDTO;
import cl.duoc.inventario.service.InventarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

public class InventarioControllerTest {

    private MockMvc mockMvc;

    @Mock
    private InventarioService inventarioService;

    @Mock
    private AuthClient authClient;

    @InjectMocks
    private InventarioController inventarioController;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        mockMvc = MockMvcBuilders.standaloneSetup(inventarioController).build();
    }

    @Test
    public void crearMovimiento_ConClaveSecreta_DebeRetornarOk() throws Exception {
        when(inventarioService.actualizarStock(any(MovimientoRequestDTO.class)))
                .thenReturn("Stock actualizado. Saldo actual: 30");

        String jsonBody = "{\n" +
                "  \"idProducto\": 1,\n" +
                "  \"cantidad\": 10\n" +
                "}";

        mockMvc.perform(post("/api/v1/inventario/movimiento")
                .header("X-Internal-Secret", "clave-secreta-palace-123")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Operación exitosa"))
                .andExpect(jsonPath("$.data").value("Stock actualizado. Saldo actual: 30"));
    }
}