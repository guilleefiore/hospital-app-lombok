package hospital.app;

import hospital.entidades.*;
import hospital.enums.*;
import hospital.repositorio.InMemoryRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        // ==== 1) Repos genéricos (uno por tipo) ====
        InMemoryRepository<Hospital>     repoHosp = new InMemoryRepository<>();
        InMemoryRepository<Departamento> repoDep  = new InMemoryRepository<>();
        InMemoryRepository<Sala>         repoSala = new InMemoryRepository<>();
        InMemoryRepository<Medico>       repoMed  = new InMemoryRepository<>();
        InMemoryRepository<Paciente>     repoPac  = new InMemoryRepository<>();
        InMemoryRepository<Cita>         repoCita = new InMemoryRepository<>();

        // ==== 2) Entidades (builders de Lombok) ====
        Hospital hosp = Hospital.builder()
                .nombre("Hospital Central")
                .direccion("Av. Salud 123")
                .telefono("261-0000")
                .build();

        Departamento cardio = Departamento.builder()
                .nombre("Cardiología")
                .especialidad(EspecialidadMedica.CARDIOLOGIA)
                .hospital(hosp)
                .build();

        Sala sala101 = Sala.builder()
                .numero("101")
                .tipo("Consultorio")
                .departamento(cardio)
                .build();

        Medico med = Medico.builder()
                .dni("20111222")
                .nombre("Ana")
                .apellido("López")
                .fechaNacimiento(LocalDate.of(1980, 5, 1))
                .tipoSangre(TipoSangre.A_POSITIVO)
                .matricula(new Matricula("M-123"))
                .especialidad(EspecialidadMedica.CARDIOLOGIA)
                .departamento(cardio)
                .build();

        Paciente pac = Paciente.builder()
                .dni("30123456")
                .nombre("Juan")
                .apellido("Paz")
                .fechaNacimiento(LocalDate.of(1995, 3, 10))
                .tipoSangre(TipoSangre.O_POSITIVO)
                .telefono("261-555")
                .direccion("San Juan 200")
                .hospital(hosp)
                .build();

        // Historia clínica (helper con Lombok @Builder)
        pac.setHistoriaClinica(HistoriaClinica.of(pac));

        // ==== 3) Guardar en repos (autoasigna id) ====
        repoHosp.save(hosp);
        repoDep.save(cardio);
        repoSala.save(sala101);
        repoMed.save(med);
        repoPac.save(pac);

        System.out.println("IDs autoasignados -> Hosp:" + hosp.getId()
                + " Dep:" + cardio.getId()
                + " Sala:" + sala101.getId()
                + " Med:" + med.getId()
                + " Pac:" + pac.getId());

        // ==== 4) Programar una cita y guardarla ====
        Cita cita = Cita.builder()
                .paciente(pac)
                .medico(med)
                .sala(sala101)
                .fechaHora(LocalDateTime.now().plusDays(1))
                .costo(new BigDecimal("5000"))
                .estado(EstadoCita.PROGRAMADA)
                .observaciones("Control post operatorio")
                .build();
        repoCita.save(cita);
        System.out.println("Cita id: " + cita.getId());

        // ==== 5) Mostrar relaciones clave (para la corrección) ====
        System.out.println("Hospital: " + hosp.getNombre());
        System.out.println("Departamento: " + cardio.getNombre()
                + " (" + cardio.getEspecialidad() + ")");
        System.out.println("Sala: " + sala101.getNumero() + " - " + sala101.getTipo());
        System.out.println("Médico: " + med.getNombre() + " " + med.getApellido()
                + " / Matrícula: " + med.getMatricula().getNumero());
        System.out.println("Paciente: " + pac.getNombre() + " " + pac.getApellido());
        System.out.println("Historia clínica nro: " + pac.getHistoriaClinica().getNumeroHistoria());

        // ==== 6) Consultas CRUD rápidas ====
        System.out.println("Pacientes totales: " + repoPac.findAll().size());
        System.out.println("Buscar Paciente por id=" + pac.getId() + " -> " + repoPac.findById(pac.getId()));
        System.out.println("Pacientes por 'dni=30123456': " + repoPac.genericFindByField("dni", "30123456"));

        // Update de un campo por id (reflexión)
        repoPac.genericUpdate(pac.getId(), "telefono", "261-777");
        System.out.println("Teléfono actualizado: " + repoPac.findById(pac.getId()).get().getTelefono());

        // Listar citas antes de borrar
        System.out.println("Citas totales: " + repoCita.findAll().size());
        repoCita.findAll().forEach(c ->
                System.out.println("Cita -> fecha: " + c.getFechaHora()
                        + ", paciente: " + c.getPaciente().getDni()
                        + ", médico: " + c.getMedico().getDni()
                        + ", sala: " + c.getSala().getNumero()
                        + ", estado: " + c.getEstado()
                        + ", costo: " + c.getCosto())
        );

        // Eliminar la cita (ejemplo de delete)
        boolean eliminado = repoCita.genericDelete(cita.getId());
        System.out.println("Cita eliminada? " + eliminado);
    }
}
