package hospital.entidades;

import hospital.enums.EspecialidadMedica;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"hospital","medicos","salas"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder

public class Departamento {
    private Long id;  // requerido por InMemoryRepository

    @EqualsAndHashCode.Include
    private String nombre;

    private EspecialidadMedica especialidad;
    private Hospital hospital;

    @Builder.Default
    private List<Medico> medicos = new ArrayList<>();

    @Builder.Default
    private List<Sala> salas = new ArrayList<>();
}
