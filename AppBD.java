import java.sql.SQLException;
import java.util.List;

public class AppBD {
    public static void main(String[] args) throws SQLException {
        String url = System.getenv().getOrDefault("DB_URL",
                "jdbc:mysql://127.0.0.1:3306/rescate_fauna?allowPublicKeyRetrieval=true&sslMode=DISABLED");
        String usuario = System.getenv().getOrDefault("MYSQL_USER", "rescate");
        String clave = System.getenv("MYSQL_PASSWORD");
        if (clave == null || clave.isEmpty()) {
            throw new IllegalStateException("Configure MYSQL_PASSWORD antes de ejecutar.");
        }

        RepositorioRescate repositorio = new RepositorioMySQL(url, usuario, clave);
        List<Paciente> pacientes = repositorio.listarPacientes();
        List<Veterinario> veterinarios = repositorio.listarVeterinarios();
        List<Tratamiento> tratamientos = repositorio.listarTratamientos();

        System.out.println("PACIENTES DEL CENTRO DE RESCATE");
        for (Paciente paciente : pacientes) {
            System.out.println(paciente.getCodigo() + " | " + paciente.getEspecie()
                    + " | " + paciente.getMotivoIngreso());
        }
        System.out.println("\nVETERINARIOS");
        for (Veterinario veterinario : veterinarios) {
            System.out.println(veterinario.getCodigo() + " | " + veterinario.getNombre()
                    + " | " + veterinario.getEspecialidad());
        }
        System.out.println("\nTRATAMIENTOS");
        for (Tratamiento tratamiento : tratamientos) {
            System.out.println(tratamiento.getCodigo() + " | "
                    + tratamiento.getPaciente().getEspecie() + " | "
                    + tratamiento.getVeterinario().getNombre() + " | "
                    + tratamiento.getDescripcion() + " | " + tratamiento.getEstado());
        }
    }
}
