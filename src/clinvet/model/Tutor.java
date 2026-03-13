package clinvet.model;

import java.util.ArrayList;
import java.util.List;

public class Tutor {
    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;        // 👈 NOVO CAMPO
    private String endereco;
    private List<Animal> animais;

    // Construtor vazio
    public Tutor() {
        this.animais = new ArrayList<>();
    }

    // Construtor com parâmetros (sem ID e sem a lista)
    public Tutor(String nome, String cpf, String telefone, String email, String endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;       // 👈 NOVO
        this.endereco = endereco;
        this.animais = new ArrayList<>();
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    // 👈 NOVOS MÉTODOS para email
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public List<Animal> getAnimais() { return animais; }
    public void setAnimais(List<Animal> animais) { this.animais = animais; }

    // Método auxiliar para adicionar um animal à lista
    public void adicionarAnimal(Animal animal) {
        this.animais.add(animal);
        animal.setTutor(this);
    }

    @Override
    public String toString() {
        return "Tutor: " + nome + " (CPF: " + cpf + ")";
    }
}