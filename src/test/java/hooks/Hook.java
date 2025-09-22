package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.*;
import static io.restassured.RestAssured.*;
public class Hook {



    @Before
    public void BeforeScenario(){
        System.out.println("<------------------ Scenario Start--------------->");
        requestSpecification=new RequestSpecBuilder()
        .setBaseUri("https://petstore.swagger.io")
                .setBasePath("v2/")
                .build();

        responseSpecification =new  ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .build();


     config=config().logConfig
               (LogConfig.logConfig().enableLoggingOfRequestAndResponseIfValidationFails(LogDetail.ALL));

    }
    @After
    public void afterScenario(){
        System.out.println("<------------------ Scenario Ends--------------->");

    }

}
