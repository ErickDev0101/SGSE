package BACKEND;
import java.sql.*;

public class ClienteDAO {
    // Este método salva o CLIENTE técnico
    public int salvar(Cliente cliente) {
        String sql = "INSERT INTO clientes (nome, cpf, consumo, estado, nivel_ambiente) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, cliente.nome);
            stmt.setString(2, cliente.cpf);
            stmt.setDouble(3, cliente.consumoMensal);
            stmt.setString(4, cliente.estado);
            stmt.setString(5, cliente.nivelAmbiente.toString());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            System.out.println("Erro ao salvar cliente: " + e.getMessage());
        }
        return -1;
    }
}