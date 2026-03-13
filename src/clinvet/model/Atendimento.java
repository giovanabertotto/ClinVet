package clinvet.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Atendimento {
    private int id;
    private LocalDateTime dataHora;
    private String sintomas;
    private String diagnostico;
    private String procedimentos;
    private Animal animal;

    // Construtor vazio
    public Atendimento() {}

    // Construtor com parâmetros
    public Atendimento(LocalDateTime dataHora, String sintomas, String diagnostico, String procedimentos) {
        this.dataHora = dataHora;
        this.sintomas = sintomas;
        this.diagnostico = diagnostico;
        this.procedimentos = procedimentos;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getSintomas() { return sintomas; }
    public void setSintomas(String sintomas) { this.sintomas = sintomas; }

    public String getDiagnostico() { return diagnostico; }
    public void setDiagnostico(String diagnostico) { this.diagnostico = diagnostico; }

    public String getProcedimentos() { return procedimentos; }
    public void setProcedimentos(String procedimentos) { this.procedimentos = procedimentos; }

    public Animal getAnimal() { return animal; }
    public void setAnimal(Animal animal) { this.animal = animal; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "Atendimento em " + dataHora.format(formatter) + " - Animal: " + (animal != null ? animal.getNome() : "N/A");
    }
}