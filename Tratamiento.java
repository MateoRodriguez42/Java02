public class Tratamiento {
    private String codigo;
    private Paciente paciente;
    private Veterinario veterinario;
    private String descripcion;
    private String estado;

    public Tratamiento(String codigo, Paciente paciente, Veterinario veterinario,
                       String descripcion, String estado) {
        this.codigo = codigo;
        this.paciente = paciente;
        this.veterinario = veterinario;
        this.descripcion = descripcion;
        this.estado = estado;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public Paciente getPaciente() {
        return this.paciente;
    }

    public Veterinario getVeterinario() {
        return this.veterinario;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
