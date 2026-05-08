package utils;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public final class JsonUtils {

    private JsonUtils() {
        throw new UnsupportedOperationException("Clase utilitaria - no instanciable");
    }

    public static String cargarJson(String nombreArchivo) {
        ClassLoader classLoader = JsonUtils.class.getClassLoader();
        try (InputStream inputStream = classLoader.getResourceAsStream("jsons/" + nombreArchivo);
             Scanner scanner = new Scanner(inputStream, StandardCharsets.UTF_8.name())) {
            return scanner.useDelimiter("\\A").next();
        } catch (Exception e) {
            throw new IllegalStateException("❌ Error cargando JSON: " + nombreArchivo, e);
        }
    }

    public enum TipoExcepcion {
        GESTION_AUTOMATIC("aproAutomatic.json"),
        GESTION_MANUAL("aproManual.json"),
        GESTION_MANUAL_DOS_APROBADORES("aprobManualDobleAprobador.json");

        private final String archivoJson;

        TipoExcepcion(String archivoJson) {
            this.archivoJson = archivoJson;
        }

        public String getArchivoJson() {
            return archivoJson;
        }
    }
}
