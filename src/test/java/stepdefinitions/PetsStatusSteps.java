package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class PetsStatusSteps {
    Response response;

    @When("I retrieve pets with status {string}")
    public void i_retrieve_pets_with_status(String string) {
      /*  https://petstore.swagger.io/v2/pet/findByStatus?status=sold*/
        response=given()
                .pathParam("path","findByStatus")
                .queryParam("status",string)
                .get("pet/{path}");
        System.out.println(string);

    }

    @Then("the GET response code should be correct")
    public void the_get_response_code_should_be_correct() {
        response.then()
                .statusCode(201)
                .log().all();
    }

}
