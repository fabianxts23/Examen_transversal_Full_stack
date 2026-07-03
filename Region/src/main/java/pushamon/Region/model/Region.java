package pushamon.Region.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "regiones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Region {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder los 100 caracteres")
    @Column(nullable = false, length = 100, unique = true)
    private String nombre;

    @Size(max = 50, message = "El clima predominante no puede exceder los 50 caracteres")
    @Column(name = "clima_predominante", length = 50)
    private String climaPredominante;

    @Min(value = 1, message = "La generación mínima es 1")
    @Max(value = 9, message = "La generación máxima es 9")
    @Column
    private Integer generacion;

    @Min(value = 0, message = "El número de ciudades no puede ser negativo")
    @Column(name = "numero_ciudades")
    private Integer numeroCiudades;

    @Min(value = 0, message = "El número de gimnasios no puede ser negativo")
    @Column(name = "numero_gimnasios")
    private Integer numeroGimnasios;
}