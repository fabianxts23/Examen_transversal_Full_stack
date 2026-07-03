package pushamon.Region.mapper;


import org.springframework.stereotype.Component;
import pushamon.Region.DTO.RegionDTO;
import pushamon.Region.model.Region;

import java.util.List;

@Component
public class RegionMapper {

    public RegionDTO toDTO(Region region) {
        if (region == null) return null;
        RegionDTO dto = new RegionDTO();
        dto.setNombre(region.getNombre());
        dto.setClimaPredominante(region.getClimaPredominante());
        dto.setGeneracion(region.getGeneracion());
        dto.setTotalLugares((region.getNumeroCiudades() != null ? region.getNumeroCiudades() : 0)
                + (region.getNumeroGimnasios() != null ? region.getNumeroGimnasios() : 0));
        return dto;
    }

    public List<RegionDTO> toDTOList(List<Region> listado) {
        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}