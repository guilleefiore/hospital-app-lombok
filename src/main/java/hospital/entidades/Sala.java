package hospital.entidades;

import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"departamento","citas"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder

public class Sala {
    private Long id;  // requerido por InMemoryRepository

    @EqualsAndHashCode.Include
    private String numero;

    private String tipo;
    private Departamento departamento;

    @Builder.Default
    private List<Cita> citas = new ArrayList<>();
}
