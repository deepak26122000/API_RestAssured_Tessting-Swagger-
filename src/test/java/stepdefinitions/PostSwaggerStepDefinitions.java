package stepdefinitions;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import POJO.Pet;
import utilities.ObjectMap;

import java.util.*;

public class PostSwaggerStepDefinitions {
    Pet pet = new Pet();
    Response response;
    ObjectMapper objectMapper=new ObjectMapper();
    @Given("I set up the pet with details")
    public void i_set_up_the_pet_with_details(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps(String.class, String.class).get(0);
        pet.setId(Integer.parseInt(data.get("id")));
        pet.setName(data.get("name"));
        pet.setStatus(data.get("status"));

    }

    @And("I set up the category")
    public void i_set_up_the_category(io.cucumber.datatable.DataTable dataTable) {
        Map<String, Object> category = new HashMap<>();
        Map<String, String> data = dataTable.asMaps(String.class, String.class).get(0);

        category.put("id", Integer.parseInt(data.get("id")));
        category.put("name", data.get("name"));


        pet.setCategory(category);
    }

    @And("I set up the photoUrls")
    public void i_set_up_the_photo_urls(io.cucumber.datatable.DataTable dataTable) {
        List<String> photoURls = new ArrayList<>();
        for (Map<String, String> data : dataTable.asMaps(String.class, String.class)) {
            photoURls.add(data.get("photoUrls"));
        }
        pet.setPhotoUrls(photoURls);

    }

    @And("I set up the tags")
    public void i_set_up_the_tags(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, Object>> tags = new ArrayList<>();
        for (Map<String, String> data : dataTable.asMaps(String.class, String.class)) {
            Map<String, Object> tag = new HashMap<>();
            tag.put("id", Integer.parseInt(data.get("id")));
            tag.put("name", data.get("name"));
            tags.add(tag);
        }
        pet.setTags(tags);

    }

    @When("I send a POST request")
    public void i_send_a_post_request_to() throws Exception {
        String payload = objectMapper.writeValueAsString(pet);
     ObjectMap.requestSchemaValidation(payload);
        response = given()
        /*https://petstore.swagger.io/v2/pet*/
                .body(payload)
                .contentType(ContentType.JSON)
                .post("/pet");

    }

    @Then("the response code should be correct")
    public void the_response_code_should_be() {

        response.then()
                .statusCode(200)
               /*  Schema validation After sending*/
                    .assertThat()
                    .body(matchesJsonSchemaInClasspath("pet-Schema.json"))
                    /*Validating the data*/
                    .body("id", equalTo(pet.getId()))
                    .body("name",equalTo(pet.getName()))
                    .body("status",equalTo(pet.getStatus()))
                    .body("category.id",equalTo(pet.getCategory().get("id")))
                    .body("category.name",equalTo(pet.getCategory().get("name")))
                    .body("tags.id",hasItems(pet.getTags().get(0).get("id"),pet.getTags().get(1).get("id")))
                    .body("tags.name",hasItems(pet.getTags().get(0).get("name"),pet.getTags().get(1).get("name")))
                    .body("photoUrls", hasItems(pet.getPhotoUrls().get(0), pet.getPhotoUrls().get(1)));

                    /*extract data*/
            int id=response.path("id");
            String name=response.path("name");
           String  status=response.then().extract().path("status");
            List<Map<String,Object>> tags = response.jsonPath().getList("tags");
            String category = response.jsonPath().getString("category.id");
         String photoUrls=response.jsonPath().getString("photoUrls[0]");

            System.out.println("id "+id);
            System.out.println("name "+name);
            System.out.println("status "+status);
            System.out.println("tags "+tags);
            System.out.println("category "+category);
            System.out.println("photoUrls "+photoUrls);

    }

}
