package api;

import utils.PropertyReader;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class CurrencyApi {

    private static final String PATH = PropertyReader.getProperty("onliner.currency.uri");

    public String getCurrency(String currencyName, int statusCode, String header, String type) {
        return given()
                    .log().all()
                .when()
                    .get(getUri(currencyName))
                .then().log().all()
                    .statusCode(statusCode)
                    .header(header, containsString(type))
                    .body("amount", matchesPattern("^\\d+,\\d{4}$"))
                    .body("$", hasKey("amount"))
                    .body("$", hasKey("grow"))
                    .body("$", hasKey("scale"))
                    .extract().asString();
    }

    private String getUri(String currencyName) {
        return PATH.formatted(currencyName);
    }
}
