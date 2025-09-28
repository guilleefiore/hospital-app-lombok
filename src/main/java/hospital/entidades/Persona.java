package hospital.entidades;

import hospital.enums.TipoSangre;
import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalDate;

@Getter @Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true) // indica que no se use equals/hashCode, salvo que yo lo marque

public abstract class Persona {
    @EqualsAndHashCode.Include
    private String dni; // igualdad SOLO por dni

    private String nombre;
    private String apellido;
    private LocalDate fechaNacimiento;
    private TipoSangre tipoSangre;
}
