package Veterinaria.p;

public class Perro extends Animal {
    private String raza;
    private String nivelEntrenamiento;

    public Perro(String chipID, String nombre, String fechaNacimiento, double peso,
                 boolean esPacienteActivo, String raza, String nivelEntrenamiento) {
        super(chipID, nombre, "Perro", fechaNacimiento, peso, esPacienteActivo);
        this.raza = raza;
        this.nivelEntrenamiento = nivelEntrenamiento;
    }

    public String getRaza() { return raza; }
    public String getNivelEntrenamiento() { return nivelEntrenamiento; }

    public void setRaza(String raza) { this.raza = raza; }
    public void setNivelEntrenamiento(String nivelEntrenamiento) { this.nivelEntrenamiento = nivelEntrenamiento; }


    public String mostrarInfo() {
        return super.mostrarInfo() + " / Raza: " + raza;
    }
}
