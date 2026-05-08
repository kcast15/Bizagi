package integration;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import utils.JsonUtils;

import java.util.logging.Level;
import java.util.logging.Logger;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertNotNull;

public class BizagiExcepcionService {

    private static final Logger LOGGER = Logger.getLogger(BizagiExcepcionService.class.getName());

    private static final String CONTENT_TYPE = "Content-Type";
    private static final String APPLICATION_JSON = "application/json";
    private static final String APPLICATION_FORM = "application/x-www-form-urlencoded";
    private static final String AUTHORIZATION = "Authorization";

    private static final String BASE_URI_CASE = "http://kariteslxvp696:8004";
    private static final String BASE_URI_TOKEN = "https://test-bpmccial-bancodebogota.bizagi.com";


    /**
     * Método público para avanzar una excepción enviando el número PC.
     */
    public void avanzarExcepcionConNumeroPc(String numeroPc, JsonUtils.TipoExcepcion tipo) {
        String idCaso = obtenerIdCaso(numeroPc);
        String token = obtenerToken();
        String requestBody = JsonUtils.cargarJson(tipo.getArchivoJson());
        avanzarExcepcion(idCaso, token, requestBody);
    }

    private String obtenerIdCaso(String numeroPc) {
        RestAssured.baseURI = BASE_URI_CASE;

        Response response = given()
                .header(CONTENT_TYPE, APPLICATION_JSON)
                .when()
                .get("/mockBizagiResponse/v1/bizagiCase/IdentificarExcepciones/" + numeroPc);

        JsonPath jsonPath = response.jsonPath();
        String idCaso = jsonPath.getString("idCase");

        if (LOGGER.isLoggable(Level.INFO)) {
            LOGGER.info(String.format("✅ ID case obtenido: %s", idCaso));
        }
        assertNotNull(idCaso, "El id del caso es nulo");

        return idCaso;
    }

    private String obtenerToken() {
        RestAssured.baseURI = BASE_URI_TOKEN;

        String requestBody = "grant_type=client_credentials&scope=api";

        Response response = given()
                .header(CONTENT_TYPE, APPLICATION_FORM)
                .header(AUTHORIZATION, "Basic NTY1ZTlmMDg4YzE4NDE0YWNlZDcyODZmNzJkNGY4ZWNhNTdhNjhiYTU2YjZjOTVmMzI3OTgzN2FkYTBhODFiOTpmZDEyODRkNDNkMjM5MjczNjFmZTZlMTY3ODA2MDU4NjFjYjBmZTFmYzljNGE1Yjc3ZDZmOWU5ODIzYTg3MzRj") // ⚠️ Reemplaza con tu clave real
                .body(requestBody)
                .when()
                .post("/oauth2/server/token");

        JsonPath jsonPath = response.jsonPath();
        String token = jsonPath.getString("access_token");

        if (LOGGER.isLoggable(Level.INFO)) {
            LOGGER.info(String.format("🔐 Token obtenido: %s", token));
        }
        assertNotNull(token, "El token es nulo");

        return token;
    }

    private void avanzarExcepcion(String idCaso, String token, String requestBody) {
        RestAssured.baseURI = BASE_URI_TOKEN;

        Response response = given()
                .header(CONTENT_TYPE, APPLICATION_JSON)
                .header(AUTHORIZATION, "Bearer " + token)
                .body(requestBody)
                .when()
                .post("/odata/data/cases(" + idCaso + ")/events(IdentificarExcepciones)/next");

        response.then().statusCode(200);
        if (LOGGER.isLoggable(Level.INFO)) {
            LOGGER.info(String.format("🚀 Excepción avanzada correctamente para el caso: %s", idCaso));
        }
    }
}
