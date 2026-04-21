package APITBC;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import java.util.List;

public class TbcAPI {
    @Test
    public void test(){
      /* Response response = RestAssured.given()
                .baseUri("https://apigw.tbcbank.ge")
                .accept(ContentType.JSON)
                .when()
                .get("/api/v1/marketing/segments/blog/ka-GE");//ენდფოინთი
                .then()
                .statusCode(200)


       List<String> names = response.jsonPath().getList("name");// წამოიღებს ნეიმების ლისტს
        System.out.println(names);
        System.out.println(response.asPrettyString());
*/
                RestAssured.given()
                .baseUri("https://apigw.tbcbank.ge")
                .accept(ContentType.JSON)
                .when()
                .get("/api/v1/marketing/segments/blog/ka-GE")//ენდფოინთი
                .then()
                .statusCode(200)
                .body("name",everyItem (not(emptyOrNullString())));


    }
}
