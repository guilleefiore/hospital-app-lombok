package hospital.entidades;

import lombok.Builder;
import lombok.ToString;
import lombok.Value;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Value
@ToString(exclude = "paciente")

public class HistoriaClinica {
    String numeroHistoria;
    Paciente paciente;
    LocalDateTime fechaCreacion;
    List<String> diagnosticos;
    List<String> tratamientos;
    List<String> alergias;

    @Builder
    private HistoriaClinica(
            String numeroHistoria,
            Paciente paciente,
            LocalDateTime fechaCreacion,
            List<String> diagnosticos,
            List<String> tratamientos,
            List<String> alergias
    ) {
        this.paciente = paciente;
        this.fechaCreacion = (fechaCreacion != null) ? fechaCreacion : LocalDateTime.now();
        this.numeroHistoria = (numeroHistoria != null)
                ? numeroHistoria
                : ("HC-" + (paciente != null ? paciente.getDni() : "SIN-DNI") + "-" + this.fechaCreacion.getYear());
        this.diagnosticos = (diagnosticos != null) ? diagnosticos : new ArrayList<>();
        this.tratamientos = (tratamientos != null) ? tratamientos : new ArrayList<>();
        this.alergias = (alergias != null) ? alergias : new ArrayList<>();
    }

    public static HistoriaClinica of(Paciente p) {
        return HistoriaClinica.builder().paciente(p).build();
    }
}
