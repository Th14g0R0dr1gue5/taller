package Veterinaria.p;

import java.util.List;

public class Gato extends Animal {
    private String temperamento;
    private List<String> historialVacunas;

    public Gato(String chipID, String nombre, String fechaNacimiento, double peso,
                boolean esPacienteActivo, String temperamento, List<String> historialVacunas) {
        super(chipID, nombre, "Gato", fechaNacimiento, peso, esPacienteActivo);
        this.temperamento = temperamento;
        this.historialVacunas = historialVacunas;
    }

    public String getTemperamento() { return temperamento; }
    public List<String> getHistorialVacunas() { return historialVacunas; }

    public void setTemperamento(String temperamento) { this.temperamento = temperamento; }
    public void setHistorialVacunas(List<String> historialVacunas) { this.historialVacunas = historialVacunas; }

    @Override
    public String mostrarInfo() {
        return super.mostrarInfo() + " / Temperamento: " + temperamento;
    }
}
