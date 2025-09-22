package utilities;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStream;
import java.util.Set;

public class ObjectMap {

    static ObjectMapper objectMapper = new ObjectMapper();


    public static void requestSchemaValidation(String payload) throws IOException {

        try (InputStream schema = ObjectMap.class.getClassLoader().getResourceAsStream("pet-Schema.json")) {
            /* JsonSchemaFactory → load schema file
               JsonSchema → hold schema
               validate() → check request/response payload
               ValidationMessage → report issues
               Try with Resource*/
            JsonSchemaFactory jsonFactory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V4);
            JsonSchema jsonschema = jsonFactory.getSchema(schema);
            JsonNode jsonNode = objectMapper.readTree(payload);
            Set<ValidationMessage> er = jsonschema.validate(jsonNode);
            if (!er.isEmpty()) {
                for (ValidationMessage error : er) {
                    System.out.println("Error " + error.getMessage());
                }
            } else
                System.out.println("Request schema validation done");

        }
    }
}
