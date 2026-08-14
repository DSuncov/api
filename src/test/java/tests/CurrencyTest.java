package tests;

import api.CurrencyApi;
import enums.HttpStatusCode;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.PropertyReader;
import validators.Validator;

import static enums.ContentType.APPLICATION_JSON;
import static enums.CurrencyName.*;

public class CurrencyTest {

    private final CurrencyApi currencyApi = new CurrencyApi();
    private final Validator validator = new Validator();

    @DataProvider(name = "currencyProvider")
    public Object[][] currencyProvider() {
        return new Object[][] {
                {USD.getCurrencyName()},
                {EUR.getCurrencyName()},
                {RUB.getCurrencyName()}
        };
    }

    @Test(dataProvider = "currencyProvider")
    public void checkRates(String currencyName) {
        String uri = PropertyReader.getProperty("onliner.currency.uri").formatted(currencyName);

        String response = currencyApi.getCurrency(currencyName, HttpStatusCode.OK.getCode(),
                APPLICATION_JSON.getHeader(), APPLICATION_JSON.getType());

        validator.validateJsonSchema(HttpStatusCode.OK.getCode(), uri, PropertyReader.getProperty("json.schema.path"));
        validator.validateHeaders(HttpStatusCode.OK.getCode(), uri, APPLICATION_JSON);
        validator.validateKeys(HttpStatusCode.OK.getCode(), uri);
    }
}
