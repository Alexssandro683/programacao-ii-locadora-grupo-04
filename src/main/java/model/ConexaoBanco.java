package model;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexaoBanco {

    public Connection conectar() throws SQLException{
        Properties configuracao = new Properties();

        try (InputStream arquivo = Files.newInputStream(Path.of("config.properties"))) {

            configuracao.load(arquivo);
        } catch (IOException erro){
            throw new SQLException("Não foi possível ler config.properties na raiz do projeto.", erro);
        }

        String url = configuracao.getProperty("db.url");
        String usuario = configuracao.getProperty("db.user");
        String senha = configuracao.getProperty("db.password");

        if (url == null || url.isBlank() || usuario == null || usuario.isBlank() || senha == null || senha.isBlank()){
            throw new SQLException("Preencha db.url, db.user e db.password no config.properties.");
        }

        return DriverManager.getConnection(url, usuario, senha);
    }
}
