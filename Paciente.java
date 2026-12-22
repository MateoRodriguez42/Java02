public class Paciente {
    private String codigo;
    private String especie;
    private String motivoIngreso;

    public Paciente(String codigo, String especie, String motivoIngreso) {
        this.codigo = codigo;
        this.especie = especie;
        this.motivoIngreso = motivoIngreso;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public String getEspecie() {
        return this.especie;
    }

    public String getMotivoIngreso() {
        return this.motivoIngreso;
    }
}
