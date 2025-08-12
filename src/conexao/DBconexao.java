package conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconexao {
    private static final String URL = "jdbc:postgresql://localhost:5432/universidade_cand?charSet=UTF8";
    private static final String USER = "lenovo";
    private static final String PASSWORD = "Zito_08_1987";

    private DBconexao() { }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

