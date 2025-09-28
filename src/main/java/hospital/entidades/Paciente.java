package hospital.entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@SuperBuilder
@NoArgsConstructor
@ToString(exclude = {"hospital","citas","historiaClinica"}) // se evitan recursiones, toString gigantes...
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true) // incluye los campos de la superclase

public class Paciente extends Persona {
    private Long id; // requerido por InMemoryRepository

    private String telefono;
    private String direccion;

    private Hospital hospital;

    @Builder.Default
    private List<Cita> citas = new ArrayList<>();

    private HistoriaClinica historiaClinica;
}
