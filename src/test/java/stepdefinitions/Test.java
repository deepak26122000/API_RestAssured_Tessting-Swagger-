package stepdefinitions;
import io.cucumber.java.it.Ma;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Test {
    public static void main(String[] args) {
        Map<String,Object> data=new HashMap();
        data.put("name","Deepu");
        data.put("age","20");
        data.put("location","sirsi");
        String [] arr={"Java","Python"};
        data.put("course",arr);

        List<Map<String,Object>> list=new ArrayList<>();
        list.add(data);

        given().contentType(ContentType.JSON)
                .body(list)

                .when()
                .post();

    }

}
