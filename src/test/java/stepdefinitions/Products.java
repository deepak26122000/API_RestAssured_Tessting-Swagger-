package stepdefinitions;

import io.cucumber.java.en.*;

public class Products {
    public int statusCode;

    @Given("I hit the url of get products api endpoints")
        public void I_hit_the_url_of_get_products_api_endpoints(){


        }
    @When("I pass the url of products in the request")
    public void i_pass_the_url_of_products_in_the_request() {

    }

    @Then("I Receive status code as {int}")
    public void i_receive_status_code_as(Integer int1) {

    }
}
