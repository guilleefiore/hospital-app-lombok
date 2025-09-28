package hospital.entidades;

import hospital.enums.EspecialidadMedica;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@SuperBuilder
@NoArgsConstructor
@ToString(exclude = {"departamento","citas"})
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)

public class Medico extends Persona {
    private Long id;  // requerido por InMemoryRepository

    private Matricula matricula;
    private EspecialidadMedica especialidad;

    private Departamento departamento;

    @Builder.Default
    private List<Cita> citas = new ArrayList<>();
}
