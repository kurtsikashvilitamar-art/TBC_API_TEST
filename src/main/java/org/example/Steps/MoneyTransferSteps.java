package org.example.Steps;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.example.data.Constants;
import org.example.models.MoneyTransferSystem; // ← აქ გასწორდა

import java.util.Arrays;
import java.util.List;

public class MoneyTransferSteps {

    private Response response;
    private List<MoneyTransferSystem> systems;

    public MoneyTransferSteps getSystems() {
        response = RestAssured.given()
                .baseUri(Constants.BASE_URL)
                .accept(ContentType.JSON)
                .when()
                .get(Constants.MONEY_TRANSFER_ENDPOINT);
        return this;
    }

    public MoneyTransferSteps validateStatusCode() {
        response.then().statusCode(200);
        return this;
    }

    public MoneyTransferSteps deserializeSystems() {
        this.systems = Arrays.asList(
                response.as(MoneyTransferSystem[].class)
        );
        return this;
    }

    public List<MoneyTransferSystem> getSystemsList() {
        return systems;
    }

    public Response getResponse() {
        return response;
    }
}