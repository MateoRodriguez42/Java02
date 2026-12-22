import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class RepositorioMySQL implements RepositorioRescate {
    private final String url;
    private final String usuario;
    private final String clave;

    public RepositorioMySQL(String url, String usuario, String clave) {
        this.url = url;
        this.usuario = usuario;
        this.clave = clave;
    }

    @Override
    public List<Paciente> listarPacientes() throws SQLException {
        List<Paciente> pacientes = new ArrayList<>();
        String sql = "SELECT codigo, especie, motivo_ingreso FROM paciente ORDER BY codigo";
        try (Connection conexion = DriverManager.getConnection(url, usuario, clave);
             Statement sentencia = conexion.createStatement();
             ResultSet datos = sentencia.executeQuery(sql)) {
            while (datos.next()) {
                pacientes.add(new Paciente(datos.getString("codigo"),
                        datos.getString("especie"), datos.getString("motivo_ingreso")));
            }
        }
        return pacientes;
    }

    @Override
    public List<Veterinario> listarVeterinarios() throws SQLException {
        List<Veterinario> veterinarios = new ArrayList<>();
        String sql = "SELECT codigo, nombre, especialidad FROM veterinario ORDER BY codigo";
        try (Connection conexion = DriverManager.getConnection(url, usuario, clave);
             Statement sentencia = conexion.createStatement();
             ResultSet datos = sentencia.executeQuery(sql)) {
            while (datos.next()) {
                veterinarios.add(new Veterinario(datos.getString("codigo"),
                        datos.getString("nombre"), datos.getString("especialidad")));
            }
        }
        return veterinarios;
    }

    @Override
    public List<Tratamiento> listarTratamientos() throws SQLException {
        List<Tratamiento> tratamientos = new ArrayList<>();
        String sql = """
                SELECT t.codigo, t.descripcion, t.estado,
                       p.codigo AS paciente_codigo, p.especie, p.motivo_ingreso,
                       v.codigo AS veterinario_codigo, v.nombre, v.especialidad
                FROM tratamiento t
                JOIN paciente p ON p.codigo = t.paciente_codigo
                JOIN veterinario v ON v.codigo = t.veterinario_codigo
                ORDER BY t.codigo
                """;
        try (Connection conexion = DriverManager.getConnection(url, usuario, clave);
             Statement sentencia = conexion.createStatement();
             ResultSet datos = sentencia.executeQuery(sql)) {
            while (datos.next()) {
                Paciente paciente = new Paciente(datos.getString("paciente_codigo"),
                        datos.getString("especie"), datos.getString("motivo_ingreso"));
                Veterinario veterinario = new Veterinario(datos.getString("veterinario_codigo"),
                        datos.getString("nombre"), datos.getString("especialidad"));
                tratamientos.add(new Tratamiento(datos.getString("codigo"), paciente,
                        veterinario, datos.getString("descripcion"), datos.getString("estado")));
            }
        }
        return tratamientos;
    }
}
