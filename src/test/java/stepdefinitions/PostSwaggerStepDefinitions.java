package stepdefinitions;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.json.JSONObject;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import pages.Pet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PostSwaggerStepDefinitions {
    Pet pet=new Pet();
    Response response;
    @Given("I set up the pet with details")
    public void i_set_up_the_pet_with_details(DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps(String.class, String.class).get(0);
        pet.setId(Integer.parseInt(data.get("id")));
        pet.setName(data.get("name"));
        pet.setStatus(data.get("status"));

    }

    @And("I set up the category")
    public void i_set_up_the_category(io.cucumber.datatable.DataTable dataTable) {
        Map<String, String> data = dataTable.asMaps(String.class, String.class).get(0);
        Map<String, Object> category=new HashMap<>();
        category.put("id",Integer.parseInt(data.get("id")));
        category.put("name",data.get("name"));
        pet.setCategory(category);
    }

    @And("I set up the photoUrls")
    public void i_set_up_the_photo_urls(io.cucumber.datatable.DataTable dataTable) {
        List<String> photoURls=new ArrayList<>();
        for (Map<String, String> data : dataTable.asMaps(String.class, String.class)) {
            photoURls.add(data.get("photoUrls"));
        }
    pet.setPhotoUrls(photoURls);

    }

    @And("I set up the tags")
    public void i_set_up_the_tags(io.cucumber.datatable.DataTable dataTable) {
        List<Map<String, Object>> tags=new ArrayList<>();
        for(Map<String, String> data : dataTable.asMaps(String.class, String.class)){
            Map<String,Object>tag = new HashMap<>();
                    tag.put("id",Integer.parseInt(data.get("id")));
                    tag.put("name",data.get("name"));
                    tags.add(tag);
        }
        pet.setTags(tags);

    }
    @When("I send a POST request")
    public void i_send_a_post_request_to() throws JsonProcessingException {
      ObjectMapper objectMapper=new ObjectMapper();
String payload=objectMapper.writeValueAsString(pet);
        response=given()
                .baseUri("https://petstore.swagger.io")
                .basePath("/v2")
                .contentType(ContentType.JSON)
                .body(payload)
                .post("/pet");
        System.out.println(payload);

    }

    @Then("the response code should be correct")
    public void the_response_code_should_be() {
        response.then().statusCode(200).log().all();
   }

}
