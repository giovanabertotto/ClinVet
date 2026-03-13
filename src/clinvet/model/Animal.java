package clinvet.model;

import java.util.ArrayList;
import java.util.List;

public class Animal {
    private int id;
    private String nome;
    private String especie;
    private String raca;
    private int idade;
    private String cor;          // 👈 NOVO CAMPO
    private Tutor tutor;
    private List<Atendimento> atendimentos;

    // Construtor vazio
    public Animal() {
        this.atendimentos = new ArrayList<>();
    }

    // Construtor com parâmetros (sem ID, tutor e lista)
    public Animal(String nome, String especie, String raca, int idade, String cor) {
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.idade = idade;
        this.cor = cor;           // 👈 NOVO
        this.atendimentos = new ArrayList<>();
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public String getRaca() { return raca; }
    public void setRaca(String raca) { this.raca = raca; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    // 👈 NOVOS MÉTODOS para cor
    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public Tutor getTutor() { return tutor; }
    public void setTutor(Tutor tutor) { this.tutor = tutor; }

    public List<Atendimento> getAtendimentos() { return atendimentos; }
    public void setAtendimentos(List<Atendimento> atendimentos) { this.atendimentos = atendimentos; }

    // Método auxiliar para adicionar um atendimento
    public void adicionarAtendimento(Atendimento atendimento) {
        this.atendimentos.add(atendimento);
        atendimento.setAnimal(this);
    }

    @Override
    public String toString() {
        String nomeTutor = (tutor != null) ? tutor.getNome() : "Não definido";
        return "Animal: " + nome + " (" + especie + " - " + raca + "), Dono: " + nomeTutor;
    }
}