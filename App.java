import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        // Lista de pacientes
        List<Paciente> listaPacientes = new ArrayList<>();

        Paciente paciente1 = new Paciente("FS-001", "Tucán", "Lesión en un ala");
        Paciente paciente2 = new Paciente("FS-002", "Perezoso", "Hallazgo en zona urbana");
        Paciente paciente3 = new Paciente("FS-003", "Iguana", "Rescate de un incendio");

        listaPacientes.add(paciente1);
        listaPacientes.add(paciente2);
        listaPacientes.add(paciente3);

        // Lista de veterinarios
        List<Veterinario> listaVeterinarios = new ArrayList<>();

        Veterinario veterinario1 = new Veterinario("V-001", "Ana Torres", "Aves");
        Veterinario veterinario2 = new Veterinario("V-002", "Luis Vera", "Fauna silvestre");

        listaVeterinarios.add(veterinario1);
        listaVeterinarios.add(veterinario2);

        // Lista de tratamientos
        List<Tratamiento> listaTratamientos = new ArrayList<>();

        Tratamiento tratamiento1 = new Tratamiento("T-001", paciente1, veterinario1,
                "Rehabilitación del ala", "En proceso");
        Tratamiento tratamiento2 = new Tratamiento("T-002", paciente2, veterinario2,
                "Evaluación general", "Pendiente");
        Tratamiento tratamiento3 = new Tratamiento("T-003", paciente3, veterinario2,
                "Observación clínica", "En proceso");

        listaTratamientos.add(tratamiento1);
        listaTratamientos.add(tratamiento2);
        listaTratamientos.add(tratamiento3);

        tratamiento2.setEstado("Finalizado");

        // Presentación de información en consola
        System.out.println("PACIENTES DEL CENTRO DE RESCATE");
        System.out.println("Código | Especie | Motivo de ingreso");
        for (Paciente paciente : listaPacientes) {
            System.out.println(paciente.getCodigo() + " | "
                    + paciente.getEspecie() + " | " + paciente.getMotivoIngreso());
        }

        System.out.println("\nVETERINARIOS");
        System.out.println("Código | Nombre | Especialidad");
        for (Veterinario veterinario : listaVeterinarios) {
            System.out.println(veterinario.getCodigo() + " | "
                    + veterinario.getNombre() + " | " + veterinario.getEspecialidad());
        }

        System.out.println("\nTRATAMIENTOS");
        System.out.println("Código | Paciente | Veterinario | Descripción | Estado");
        for (Tratamiento tratamiento : listaTratamientos) {
            System.out.println(tratamiento.getCodigo() + " | "
                    + tratamiento.getPaciente().getEspecie() + " | "
                    + tratamiento.getVeterinario().getNombre() + " | "
                    + tratamiento.getDescripcion() + " | " + tratamiento.getEstado());
        }
    }
}
