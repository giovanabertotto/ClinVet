package clinvet.dao;

public class TesteConexao {
    public static void main(String[] args) {
        try {
            System.out.println("🔌 Testando conexão com o banco...");
            var conn = Conexao.getConnection();
            System.out.println("✅ CONECTADO COM SUCESSO!");
            conn.close();
        } catch (Exception e) {
            System.out.println("❌ ERRO: " + e.getMessage());
            e.printStackTrace();
        }
    }
}