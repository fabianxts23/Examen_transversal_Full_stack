package Pushamon.Perfil.controller;

import Pushamon.Perfil.DTO.PerfilDTO;
import Pushamon.Perfil.model.Perfil;
import Pushamon.Perfil.service.PerfilService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas en la capa Controller de Perfiles (Modo Standalone)")
class PerfilControllerTest {

    private MockMvc mockMvc;

    @Mock
    private PerfilService service;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private Perfil perfil;
    private Perfil perfilSinId;

    @BeforeEach
    void setUp() {
        PerfilController controller = new PerfilController(service);
        this.mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        perfil = Perfil.builder()
                .id(1L)
                .nombre("Ash Ketchum")
                .edad(10)
                .cantPokemon(6)
                .nivelEntrenador(50)
                .biografia("Entrenador.")
                .build();

        perfilSinId = Perfil.builder()
                .nombre("Ash Ketchum")
                .edad(10)
                .cantPokemon(6)
                .nivelEntrenador(50)
                .biografia("Entrenador.")
                .build();
    }

    @Test
    @DisplayName("GET /api/v1/perfiles - Debería retornar 200 OK y la lista de todos los perfiles")
    public void testEndpointObtenerTodos() throws Exception {
        when(service.obtenerTodos()).thenReturn((List) List.of(perfil));

        mockMvc.perform(get("/api/v1/perfiles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1)) // <-- Cambiado de $.id a $[0].id
                .andExpect(jsonPath("$[0].nombre").value("Ash Ketchum"))
                .andExpect(jsonPath("$[0].edad").value(10));
    }


    @Test
    @DisplayName("GET /api/v1/perfiles/{id} - Debería retornar 200 OK y el perfil correspondiente")
    public void testEndpointObtenerPorId() throws Exception {
        when(service.obtenerPorId(1L)).thenReturn(perfil);

        mockMvc.perform(get("/api/v1/perfiles/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Ash Ketchum"));
    }

    @Test
    @DisplayName("POST /api/v1/perfiles - Debería retornar 201 CREATED y el perfil creado")
    public void testEndpointCrear() throws Exception {
        when(service.crear(any(Perfil.class))).thenReturn(perfil);

        mockMvc.perform(post("/api/v1/perfiles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(perfilSinId)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Ash Ketchum"));
    }

    @Test
    @DisplayName("PUT /api/v1/perfiles/{id} - Debería retornar 200 OK y el perfil actualizado")
    public void testEndpointActualizar() throws Exception {
        when(service.actualizar(eq(1L), any(Perfil.class))).thenReturn(perfil);

        mockMvc.perform(put("/api/v1/perfiles/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(perfilSinId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombre").value("Ash Ketchum"));
    }

    @Test
    @DisplayName("DELETE /api/v1/perfiles/{id} - Debería retornar 204 NO CONTENT")
    public void testEndpointEliminar() throws Exception {
        doNothing().when(service).eliminar(1L);

        mockMvc.perform(delete("/api/v1/perfiles/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("GET /api/v1/perfiles/edad - Debería retornar lista filtrada por rango de edad")
    public void testEndpointPorRangoEdad() throws Exception {
        when(service.obtenerPorRangoEdad(5, 15)).thenReturn((List) List.of(perfil));

        mockMvc.perform(get("/api/v1/perfiles/edad")
                        .param("min", "5")
                        .param("max", "15"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Ash Ketchum")); // <-- Cambiado a $[0].nombre
    }


    @Test
    @DisplayName("GET /api/v1/perfiles/listado - Debería retornar listado mapeado a DTO")
    public void testEndpointListadoDTO() throws Exception {
        PerfilDTO dto = new PerfilDTO("Ash Ketchum", 10, 6, 50, "Entrenador.");
        when(service.obtenerListadoDTO()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/v1/perfiles/listado"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nombre").value("Ash Ketchum")) // <-- Cambiado a $[0].nombre
                .andExpect(jsonPath("$[0].resumen").value("Entrenador."));
    }

}