package Veterinaria.p;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class Main {
    public static void main(String[] args) {

        ClinicaVeterinaria clinica = new ClinicaVeterinaria("PetCare Quito", "Av. Amazonas", "0987654321", 10);

        Perro p1 = new Perro("C001", "Bobby", "2020-05-10", 12.5, true, "Labrador", "Alto");
        Perro p2 = new Perro("C002", "Rex", "2019-03-01", 20.0, true, "Pastor aleman", "Medio");

        Gato g1 = new Gato("C003", "Misu", "2021-09-11", 4.3, true, "Tranquilo",
                Arrays.asList("Rabia", "Triple Felina"));

        Veterinario vet = new Veterinario("Dr Juan", "V001", "Mañana", 1200);
        vet.asignarClinica(clinica);

        clinica.registrarAnimal(p1);
        clinica.registrarAnimal(p2);
        clinica.registrarAnimal(g1);

        System.out.println("\n--Animales--");
        for (Animal a : clinica.getPacientes()) {
            System.out.println(a.mostrarInfo());
        }

        System.out.println("\n--Perros--");
        for (Animal a : clinica.getPacientes()) {
            if (a instanceof Perro) System.out.println(a.mostrarInfo());
        }

        System.out.println("\n--Gatos--");
        for (Animal a : clinica.getPacientes()) {
            if (a instanceof Gato) System.out.println(a.mostrarInfo());
        }

        System.out.println("\n--Veterinario--");
        System.out.println(vet.mostrarInfo());
    }
}