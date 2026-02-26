package BACKEND;
import java.sql.*;

public class UsuarioDAO {
    // Este método salva o USUÁRIO (login/senha)
    public boolean salvar(String username, String email, String password) {
        String sql = "INSERT INTO usuarios (username, email, password) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, email);
            stmt.setString(3, password);
            return stmt.executeUpdate() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}