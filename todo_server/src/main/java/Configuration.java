import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configuration {
    public int port;
    public String host;
    public int max_licenses;

    // Se crea un objeto Configuracion a partir de un nombre de archivo, del que se cargan las propiedades.
    Configuration(String filename) throws IOException {
        FileInputStream fis = new FileInputStream(new File(filename));
        Properties properties = new Properties();
        properties.load(fis);

        this.port = Integer.parseInt(properties.getProperty("PORT"));
        this.host = properties.getProperty("HOST");
        this.max_licenses = Integer.parseInt(properties.getProperty("MAX_LICENSES"));

        fis.close();
    }
}
