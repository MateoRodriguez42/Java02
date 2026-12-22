import java.sql.SQLException;
import java.util.List;

public interface RepositorioRescate {
    List<Paciente> listarPacientes() throws SQLException;
    List<Veterinario> listarVeterinarios() throws SQLException;
    List<Tratamiento> listarTratamientos() throws SQLException;
}
