package stepdefinitions;

import POJO.Pet;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.*;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import utilities.ObjectMap;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class UpdateSteps {
    Pet pet = new Pet();
    Response response;
    public static ObjectMap objectMap=new ObjectMap();

    @Given("I Update the pet with details")
    public void i_update_the_pet_with_details(io.cucumber.datatable.DataTable dataTable) {

        Map<String, String> data = dataTable.asMaps(String.class, String.class).get(0);
        pet.setId(Integer.parseInt(data.get("id")));
        pet.setName(data.get("name"));
        pet.setStatus(data.get("status"));
    }

    @Given("I Update the category")
    public void i_update_the_category(io.cucumber.datatable.DataTable dataTable) {
        Map<String, Object> category = new HashMap<>();
        Map<String, String> data = dataTable.asMaps(String.class, String.class).get(0);

        category.put("id", Integer.parseInt(data.get("id")));
        category.put("name", data.get("name"));


        pet.setCategory(category);
    }

    @Given("I Update the photoUrls")
    public void i_update_the_photo_urls(io.cucumber.datatable.DataTable dataTable) {

        List<String> photoURls = new ArrayList<>();
        for (Map<String, String> data : dataTable.asMaps(String.class, String.class)) {
            photoURls.add(data.get("photoUrls"));
        }
        pet.setPhotoUrls(photoURls);
    }

    @Given("I update the tags")
    public void i_update_the_tags(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, Object>> tags = new ArrayList<>();
        for (Map<String, String> data : dataTable.asMaps(String.class, String.class)) {
            Map<String, Object> tag = new HashMap<>();
            tag.put("id", Integer.parseInt(data.get("id")));
            tag.put("name", data.get("name"));
            tags.add(tag);
        }
        pet.setTags(tags);
    }

    @When("I send a PUT request")
    public void i_send_a_put_request() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        String payload = objectMapper.writeValueAsString(pet);
        /**/
        https:
//petstore.swagger.io/v2/pet/**/
        response = given()
                .contentType(ContentType.JSON)
                .body(payload)
                .put("/pet");
    }

    @Then("the Update responce code should be correct")
    public void the_Update_responce_code_should_be_correct() {
        response.then()
                .body("id", equalTo(pet.getId()))
                .body("name", equalTo(pet.getName()))
                .body("status", equalTo(pet.getStatus()))
                .body("category.id", equalTo(pet.getCategory().get("id")))
                .body("category.name", equalTo(pet.getCategory().get("name")))
                .body("photoUrls",hasItems(pet.getPhotoUrls().get(0),pet.getPhotoUrls().get(1)))
                .body("tags.id",hasItems(pet.getTags().get(0).get("id"),pet.getTags().get(1).get("id")))
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("pet-Schema.json"))
                .log().all();
    }
}
