package pushamon.Region.controller;



import pushamon.Region.DTO.RegionDTO;

import pushamon.Region.model.Region;

import pushamon.Region.service.RegionService;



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

@DisplayName("Pruebas en la capa Controller de Regiones (Modo Standalone)")

class RegionControllerTest {



    private MockMvc mockMvc;



    @Mock

    private RegionService service;



    private final ObjectMapper objectMapper = new ObjectMapper();



    private Region region;

    private Region regionSinId;



    @BeforeEach

    void setUp() {

        RegionController controller = new RegionController(service);

        this.mockMvc = MockMvcBuilders.standaloneSetup(controller).build();



        region = new Region(1L, "Kanto", "Templado", 1, 10, 8);

        regionSinId = new Region(null, "Kanto", "Templado", 1, 10, 8);

    }



    @Test

    @DisplayName("GET /api/v1/regiones - Debería retornar 200 OK y la lista de todas las regiones")

    public void testEndpointObtenerTodos() throws Exception {

        when(service.obtenerTodos()).thenReturn((List) List.of(region));



        mockMvc.perform(get("/api/v1/regiones"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$[0].id").value(1))

                .andExpect(jsonPath("$[0].nombre").value("Kanto"))

                .andExpect(jsonPath("$[0].climaPredominante").value("Templado"));

    }



    @Test

    @DisplayName("GET /api/v1/regiones/{id} - Debería retornar 200 OK y la región encontrada")

    public void testEndpointObtenerPorId() throws Exception {

        when(service.obtenerPorId(1L)).thenReturn(region);



        mockMvc.perform(get("/api/v1/regiones/1"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.id").value(1))

                .andExpect(jsonPath("$.nombre").value("Kanto"));

    }



    @Test

    @DisplayName("POST /api/v1/regiones - Debería retornar 201 CREATED y la región creada")

    public void testEndpointCrear() throws Exception {

        when(service.crear(any(Region.class))).thenReturn(region);



        mockMvc.perform(post("/api/v1/regiones")

                        .contentType(MediaType.APPLICATION_JSON)

                        .content(objectMapper.writeValueAsString(regionSinId)))

                .andExpect(status().isCreated())

                .andExpect(jsonPath("$.id").value(1))

                .andExpect(jsonPath("$.nombre").value("Kanto"));

    }



    @Test

    @DisplayName("PUT /api/v1/regiones/{id} - Debería retornar 200 OK y la región actualizada")

    public void testEndpointActualizar() throws Exception {

        when(service.actualizar(eq(1L), any(Region.class))).thenReturn(region);



        mockMvc.perform(put("/api/v1/regiones/1")

                        .contentType(MediaType.APPLICATION_JSON)

                        .content(objectMapper.writeValueAsString(regionSinId)))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.id").value(1))

                .andExpect(jsonPath("$.nombre").value("Kanto"));

    }



    @Test

    @DisplayName("DELETE /api/v1/regiones/{id} - Debería retornar 204 NO CONTENT")

    public void testEndpointEliminar() throws Exception {

        doNothing().when(service).eliminar(1L);



        mockMvc.perform(delete("/api/v1/regiones/1"))

                .andExpect(status().isNoContent());

    }



    @Test

    @DisplayName("GET /api/v1/regiones/ciudades - Debería retornar lista filtrada por rango de ciudades")

    public void testEndpointPorRangoCiudades() throws Exception {

        when(service.obtenerPorRangoCiudades(5, 15)).thenReturn((List) List.of(region));



        mockMvc.perform(get("/api/v1/regiones/ciudades")

                        .param("min", "5")

                        .param("max", "15"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$[0].nombre").value("Kanto"));

    }



    @Test

    @DisplayName("GET /api/v1/regiones/listado - Debería retornar el listado mapeado a DTO")

    public void testEndpointListadoDTO() throws Exception {

        RegionDTO dto = new RegionDTO("Kanto", "Templado", 1, 18);

        when(service.obtenerListadoDTO()).thenReturn(List.of(dto));



        mockMvc.perform(get("/api/v1/regiones/listado"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$[0].nombre").value("Kanto"))

                .andExpect(jsonPath("$[0].totalLugares").value(18));

    }

}