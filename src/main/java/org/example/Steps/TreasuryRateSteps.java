package org.example.Steps;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.example.data.Constants;
import org.example.models.TreasuryRate;

import java.util.Arrays;
import java.util.List;

public class TreasuryRateSteps {

    private Response response;
    private List<TreasuryRate> rates;


    public TreasuryRateSteps getRates() {
        response = RestAssured.given()
                .baseUri(Constants.BASE_URL)
                .accept(ContentType.JSON)
                .when()
                .get(Constants.TREASURY_ENDPOINT);
        return this;
    }


    public TreasuryRateSteps validateStatusCode() {
        response.then().statusCode(200);
        return this;
    }


    public TreasuryRateSteps deserializeRates() {
        this.rates = Arrays.asList(
                response.as(TreasuryRate[].class)
        );
        return this;
    }


    public List<TreasuryRate> getRatesList() {
        return rates;
    }


    public Response getResponse() {
        return response;
    }
}