package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import java.io.File;

public class UploadImageSteps {
    int id;
    String additionalData;
    File file;
    Response response;
    @Given("I have a pet with ID {int}")
    public void i_have_a_pet_with_id(Integer int1) {
        this.id = int1;
    }

    @Given("I set additional metadata {string}")
    public void i_set_additional_metadata(String additionalData) {
        this.additionalData = additionalData;
    }

    @Given("I select an image file {string}")
    public void i_select_an_image_file(String filePath) {
        this.file=new File(filePath);
    }

    @When("I upload the image to the pet")
    public void i_upload_the_image_to_the_pet() {
        //https://petstore.swagger.io/v2/pet/101/uploadImage

                response= given()
                        .pathParam("pet","pet")
                        .multiPart("file",file)
                        .multiPart("additionalMetadata",additionalData)
                        .pathParam("id",id)
                        .post("/{pet}/{id}/uploadImage");
    }

    @Then("the response code should be {int}")
    public void the_response_code_should_be(Integer int1) {
        response.then().statusCode(int1)
                .log().all();


    }
}
