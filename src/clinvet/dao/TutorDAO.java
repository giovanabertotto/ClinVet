package clinvet.dao;

import clinvet.model.Tutor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TutorDAO {

    // Inserir um novo tutor no banco
    public void inserir(Tutor tutor) throws SQLException {
        String sql = "INSERT INTO tutor (nome, cpf, telefone, email, endereco) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, tutor.getNome());
            stmt.setString(2, tutor.getCpf());
            stmt.setString(3, tutor.getTelefone());
            stmt.setString(4, tutor.getEmail());
            stmt.setString(5, tutor.getEndereco());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                tutor.setId(rs.getInt(1)); // Guarda o ID gerado pelo banco
            }
        }
    }

    // Listar todos os tutores
    public List<Tutor> listarTodos() throws SQLException {
        List<Tutor> lista = new ArrayList<>();
        String sql = "SELECT * FROM tutor ORDER BY nome";
        try (Connection conn = Conexao.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Tutor t = new Tutor();
                t.setId(rs.getInt("id"));
                t.setNome(rs.getString("nome"));
                t.setCpf(rs.getString("cpf"));
                t.setTelefone(rs.getString("telefone"));
                t.setEmail(rs.getString("email"));
                t.setEndereco(rs.getString("endereco"));
                lista.add(t);
            }
        }
        return lista;
    }

    // Buscar tutor por ID
    public Tutor buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM tutor WHERE id = ?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Tutor t = new Tutor();
                t.setId(rs.getInt("id"));
                t.setNome(rs.getString("nome"));
                t.setCpf(rs.getString("cpf"));
                t.setTelefone(rs.getString("telefone"));
                t.setEmail(rs.getString("email"));
                t.setEndereco(rs.getString("endereco"));
                return t;
            }
            return null;
        }
    }

    // Buscar tutores por nome (para busca)
    public List<Tutor> buscarPorNome(String nome) throws SQLException {
        List<Tutor> lista = new ArrayList<>();
        String sql = "SELECT * FROM tutor WHERE nome LIKE ? ORDER BY nome";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + nome + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Tutor t = new Tutor();
                t.setId(rs.getInt("id"));
                t.setNome(rs.getString("nome"));
                t.setCpf(rs.getString("cpf"));
                t.setTelefone(rs.getString("telefone"));
                t.setEmail(rs.getString("email"));
                t.setEndereco(rs.getString("endereco"));
                lista.add(t);
            }
        }
        return lista;
    }

    // Atualizar tutor
    public void atualizar(Tutor tutor) throws SQLException {
        String sql = "UPDATE tutor SET nome=?, cpf=?, telefone=?, email=?, endereco=? WHERE id=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, tutor.getNome());
            stmt.setString(2, tutor.getCpf());
            stmt.setString(3, tutor.getTelefone());
            stmt.setString(4, tutor.getEmail());
            stmt.setString(5, tutor.getEndereco());
            stmt.setInt(6, tutor.getId());
            stmt.executeUpdate();
        }
    }

    // Excluir tutor
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM tutor WHERE id=?";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}