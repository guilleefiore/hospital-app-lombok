package hospital.entidades;

import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"departamentos","pacientes"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder

public class Hospital {
    private Long id;  // requerido por InMemoryRepository

    @EqualsAndHashCode.Include
    private String nombre;

    private String direccion;
    private String telefono;

    @Builder.Default
    private List<Departamento> departamentos = new ArrayList<>();

    @Builder.Default
    private List<Paciente> pacientes = new ArrayList<>();
}
