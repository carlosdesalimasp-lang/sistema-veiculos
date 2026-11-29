package veiculos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class BancoDados {
    private static final String URL = "jdbc:sqlite:veiculos.db";

    // 🆕 Carregar o driver explicitamente
    static {
        try {
            Class.forName("org.sqlite.JDBC");
            System.out.println("✅ Driver SQLite carregado!");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Driver SQLite não encontrado: " + e.getMessage());
        }
    }

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.err.println("❌ Erro ao conectar ao banco: " + e.getMessage());
            return null;
        }
    }

    public static void inicializar() {
        String sql = "CREATE TABLE IF NOT EXISTS carros (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "marca TEXT NOT NULL," +
                "modelo TEXT NOT NULL," +
                "ano INTEGER NOT NULL," +
                "cor TEXT NOT NULL," +
                "placa TEXT UNIQUE NOT NULL," +
                "chassi TEXT UNIQUE NOT NULL," +
                "portas INTEGER," +
                "combustivel TEXT," +
                "tanque REAL," +
                "potencia REAL," +
                "cambio TEXT" +
                ");";

        try (Connection conn = conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("✅ Banco de dados inicializado com sucesso!");
        } catch (SQLException e) {
            System.err.println("❌ Erro ao criar tabela: " + e.getMessage());
        }
    }

    public static void fechar(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                // Ignora
            }
        }
    }
}
