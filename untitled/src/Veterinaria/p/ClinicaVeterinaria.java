package Veterinaria.p;

import java.util.ArrayList;
import java.util.List;

public class ClinicaVeterinaria {
    private String nombre;
    private String direccion;
    private String telefono;
    private List<Animal> pacientes;
    private int capacidadMaxima;

    public ClinicaVeterinaria(String nombre, String direccion, String telefono, int capacidadMaxima) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.capacidadMaxima = capacidadMaxima;
        this.pacientes = new ArrayList<>();
    }

    public void registrarAnimal(Animal animal) {
        if (pacientes.size() < capacidadMaxima) {
            pacientes.add(animal);
            System.out.println("Animal registrado: " + animal.mostrarInfo());
        } else {
            System.out.println("La clínica está llena.");
        }
    }

    public List<Animal> getPacientes() { return pacientes; }

    public String mostrarInfo() {
        return nombre + " - Pacientes: " + pacientes.size();
    }
}
