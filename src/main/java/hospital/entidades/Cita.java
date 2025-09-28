package hospital.entidades;

import hospital.enums.EstadoCita;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter @Setter
@ToString(exclude = {"paciente","medico","sala"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder

public class Cita {
    private Long id;  // requerido por InMemoryRepository

    private Paciente paciente;
    private Medico medico;
    private Sala sala;

    private LocalDateTime fechaHora;
    private BigDecimal costo;

    @Builder.Default
    private EstadoCita estado = EstadoCita.PROGRAMADA;

    private String observaciones;

    @EqualsAndHashCode.Include
    private Long equalsId() { return id; } // usa id para equals/hashCode
}
