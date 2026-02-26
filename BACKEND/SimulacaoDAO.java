package BACKEND;
import java.sql.*;

public class SimulacaoDAO {

public void salvar(int clienteId, String tipoModulo, ResultadoProjeto r) {

    String sql = "INSERT INTO simulacao " +
            "(cliente_id, tipo_modulo, potencia, placas, area, custo, payback, lucro25, " +
            "geracao_anual, economia_anual, tarifa_kwh, regiao, fator_degradacao) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = ConnectionFactory.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, clienteId);
        stmt.setString(2, tipoModulo);
        stmt.setDouble(3, r.potencia);
        stmt.setInt(4, r.placas);
        stmt.setDouble(5, r.area);
        stmt.setDouble(6, r.custo);
        stmt.setDouble(7, r.payback);
        stmt.setDouble(8, r.lucro25Anos);

        stmt.setDouble(9, r.geracaoAnual);
        stmt.setDouble(10, r.economiaAnual);
        stmt.setDouble(11, r.tarifaKwh);
        stmt.setString(12, r.regiao);
        stmt.setDouble(13, r.fatorDegradacao);

        stmt.executeUpdate();

        System.out.println("Simulação salva com sucesso!");

    } catch (Exception e) {
        System.out.println("Erro ao salvar simulação: " + e.getMessage());
    }
}
}