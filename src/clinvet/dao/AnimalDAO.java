package clinvet.dao;

import clinvet.model.Animal;
import clinvet.model.Tutor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAO {

    // Inserir animal
    public void inserir(Animal animal) throws SQLException {
        String sql = "INSERT INTO animal (nome, especie, raca, idade, cor, tutor_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, animal.getNome());
            stmt.setString(2, animal.getEspecie());
            stmt.setString(3, animal.getRaca());
            stmt.setInt(4, animal.getIdade());
            stmt.setString(5, animal.getCor());
            stmt.setInt(6, animal.getTutor().getId());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                animal.setId(rs.getInt(1));
            }
        }
    }

    // Listar animais por tutor
    public List<Animal> listarPorTutor(int tutorId) throws SQLException {
        List<Animal> lista = new ArrayList<>();
        String sql = "SELECT * FROM animal WHERE tutor_id = ? ORDER BY nome";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, tutorId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Animal a = new Animal();
                a.setId(rs.getInt("id"));
                a.setNome(rs.getString("nome"));
                a.setEspecie(rs.getString("especie"));
                a.setRaca(rs.getString("raca"));
                a.setIdade(rs.getInt("idade"));
                a.setCor(rs.getString("cor"));
                lista.add(a);
            }
        }
        return lista;
    }

    // Listar todos os animais (para outras telas)
    public List<Animal> listarTodos() throws SQLException {
        List<Animal> lista = new ArrayList<>();
        String sql = "SELECT a.*, t.nome as tutor_nome FROM animal a JOIN tutor t ON a.tutor_id = t.id ORDER BY a.nome";
        try (Connection conn = Conexao.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Animal a = new Animal();
                a.setId(rs.getInt("id"));
                a.setNome(rs.getString("nome"));
                a.setEspecie(rs.getString("especie"));
                a.setRaca(rs.getString("raca"));
                a.setIdade(rs.getInt("idade"));
                a.setCor(rs.getString("cor"));

                Tutor t = new Tutor();
                t.setId(rs.getInt("tutor_id"));
                t.setNome(rs.getString("tutor_nome"));
                a.setTutor(t);

                lista.add(a);
            }
        }
        return lista;
    }
}