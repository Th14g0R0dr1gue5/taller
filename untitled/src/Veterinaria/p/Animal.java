package Veterinaria.p;

public class Animal {
    private String chipID;
    private String nombre;
    private String especie;
    private String fechaNacimiento;
    private double peso;
    private boolean esPacienteActivo;

    public Animal(String chipID, String nombre, String especie, String fechaNacimiento,
                  double peso, boolean esPacienteActivo) {
        this.chipID = chipID;
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
        this.esPacienteActivo = esPacienteActivo;
    }

    public String getChipID() { return chipID; }
    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public double getPeso() { return peso; }
    public boolean isEsPacienteActivo() { return esPacienteActivo; }

    public void setChipID(String chipID) { this.chipID = chipID; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setEspecie(String especie) { this.especie = especie; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }
    public void setPeso(double peso) { this.peso = peso; }
    public void setEsPacienteActivo(boolean esPacienteActivo) { this.esPacienteActivo = esPacienteActivo; }


    public String mostrarInfo() {
        return nombre + " (" + especie + ") - Chip: " + chipID;
    }
}