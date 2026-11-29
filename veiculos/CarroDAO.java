package veiculos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CarroDAO {

    // Salvar um carro NOVO no banco
    public boolean salvar(Carro carro) {
        String sql = "INSERT INTO carros (marca, modelo, ano, cor, placa, chassi, " +
                "portas, combustivel, tanque, potencia, cambio) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = BancoDados.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, carro.getMarca());
            stmt.setString(2, carro.getModelo());
            stmt.setInt(3, carro.getAnoFabricacao());
            stmt.setString(4, carro.getCor());
            stmt.setString(5, carro.getPlaca());
            stmt.setString(6, carro.getChassi());
            stmt.setInt(7, carro.getNumeroPortas());
            stmt.setString(8, carro.getTipoCombustivel());
            stmt.setDouble(9, carro.getCapacidadeTanque());
            stmt.setDouble(10, carro.getPotenciaMotor());
            stmt.setString(11, carro.getTipoCambio());

            stmt.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("⚠️ Já existe um carro com essa placa ou chassi!");
            return false;
        } catch (SQLException e) {
            System.err.println("❌ Erro ao salvar: " + e.getMessage());
            return false;
        }
    }

    // ✅ ATUALIZAR dados de um carro existente
    public boolean atualizar(Carro carro) {
        String sql = "UPDATE carros SET marca = ?, modelo = ?, ano = ?, cor = ?, " +
                "chassi = ?, portas = ?, combustivel = ?, tanque = ?, potencia = ?, cambio = ? " +
                "WHERE placa = ?";

        try (Connection conn = BancoDados.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, carro.getMarca());
            stmt.setString(2, carro.getModelo());
            stmt.setInt(3, carro.getAnoFabricacao());
            stmt.setString(4, carro.getCor());
            stmt.setString(5, carro.getChassi());
            stmt.setInt(6, carro.getNumeroPortas());
            stmt.setString(7, carro.getTipoCombustivel());
            stmt.setDouble(8, carro.getCapacidadeTanque());
            stmt.setDouble(9, carro.getPotenciaMotor());
            stmt.setString(10, carro.getTipoCambio());
            stmt.setString(11, carro.getPlaca());

            int linhas = stmt.executeUpdate();
            return linhas > 0;
        } catch (SQLException e) {
            System.err.println("❌ Erro ao atualizar: " + e.getMessage());
            return false;
        }
    }

    // Listar TODOS os carros salvos
    public List<Carro> listarTodos() {
        List<Carro> lista = new ArrayList<>();
        String sql = "SELECT * FROM carros ORDER BY marca, modelo";

        try (Connection conn = BancoDados.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Carro c = new Carro(
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("ano"),
                        rs.getString("cor"),
                        rs.getString("placa"),
                        rs.getString("chassi"),
                        rs.getInt("portas"),
                        rs.getString("combustivel"),
                        rs.getDouble("tanque"),
                        rs.getDouble("potencia"),
                        rs.getString("cambio")
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            System.err.println("❌ Erro ao listar: " + e.getMessage());
        }
        return lista;
    }

    // Buscar por placa
    public Carro buscarPorPlaca(String placa) {
        String sql = "SELECT * FROM carros WHERE placa = ?";

        try (Connection conn = BancoDados.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, placa);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Carro(
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getInt("ano"),
                        rs.getString("cor"),
                        rs.getString("placa"),
                        rs.getString("chassi"),
                        rs.getInt("portas"),
                        rs.getString("combustivel"),
                        rs.getDouble("tanque"),
                        rs.getDouble("potencia"),
                        rs.getString("cambio")
                );
            }
        } catch (SQLException e) {
            System.err.println("❌ Erro ao buscar: " + e.getMessage());
        }
        return null;
    }

    // Excluir carro
    public boolean excluir(String placa) {
        String sql = "DELETE FROM carros WHERE placa = ?";
        try (Connection conn = BancoDados.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, placa);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Erro ao excluir: " + e.getMessage());
            return false;
        }
    }
}
