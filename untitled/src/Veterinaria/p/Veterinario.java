package Veterinaria.p;

public class Veterinario {
    private String nombre;
    private String idEmpleado;
    private String turno;
    private double salario;
    private ClinicaVeterinaria clinicaAsignada;

    public Veterinario(String nombre, String idEmpleado, String turno, double salario) {
        this.nombre = nombre;
        this.idEmpleado = idEmpleado;
        this.turno = turno;
        this.salario = salario;
    }

    public void asignarClinica(ClinicaVeterinaria clinica) {
        this.clinicaAsignada = clinica;
    }

    public String mostrarInfo() {
        return nombre + " - Clínica: " +
                (clinicaAsignada != null ? clinicaAsignada.mostrarInfo() : "Sin asignar");
    }
}