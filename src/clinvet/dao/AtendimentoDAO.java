package clinvet.dao;

import clinvet.model.Atendimento;
import clinvet.model.Animal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AtendimentoDAO {

    public void inserir(Atendimento atendimento) throws SQLException {
        String sql = "INSERT INTO atendimento (data_hora, sintomas, diagnostico, procedimentos, animal_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setTimestamp(1, Timestamp.valueOf(atendimento.getDataHora()));
            stmt.setString(2, atendimento.getSintomas());
            stmt.setString(3, atendimento.getDiagnostico());
            stmt.setString(4, atendimento.getProcedimentos());
            stmt.setInt(5, atendimento.getAnimal().getId());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                atendimento.setId(rs.getInt(1));
            }
        }
    }

    public List<Atendimento> listarPorAnimal(int animalId) throws SQLException {
        List<Atendimento> lista = new ArrayList<>();
        String sql = "SELECT * FROM atendimento WHERE animal_id = ? ORDER BY data_hora DESC";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, animalId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Atendimento a = new Atendimento();
                a.setId(rs.getInt("id"));
                a.setDataHora(rs.getTimestamp("data_hora").toLocalDateTime());
                a.setSintomas(rs.getString("sintomas"));
                a.setDiagnostico(rs.getString("diagnostico"));
                a.setProcedimentos(rs.getString("procedimentos"));
                lista.add(a);
            }
        }
        return lista;
    }
}