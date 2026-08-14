package validators;

import enums.ContentType;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.hasKey;

public class Validator {

    public void validateJsonSchema(int statusCode, String uri, String schemaPath) {
        given()
                    .log().all()
                .when()
                    .get(uri)
                .then().log().all()
                    .body(matchesJsonSchemaInClasspath(schemaPath))
                    .statusCode(statusCode);
    }

    public void validateHeaders(int statusCode, String uri, ContentType contentType) {
        given()
                    .log().all()
                .when()
                    .get(uri)
                .then().log().all()
                    .statusCode(statusCode)
                    .header(contentType.getHeader(), containsString(contentType.getType()));
    }

    public void validateKeys(int statusCode, String uri) {
        given()
                    .log().all()
                .when()
                    .get(uri)
                .then().log().all()
                    .statusCode(statusCode)
                    .body("$", hasKey("amount"))
                    .body("$", hasKey("grow"))
                    .body("$", hasKey("scale"));
    }
}
