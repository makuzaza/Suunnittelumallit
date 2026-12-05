package facade;

import java.io.IOException;

public class ApiFacade {
    private HttpRequester requester = new HttpRequester();
    private ResponseHandler handler = new ResponseHandler();
    private JsonParser parser = new JsonParser();

    public String getAttributeValueFromJson(String urlString, String attributeName) throws IllegalArgumentException, IOException {
        String raw = requester.get(urlString);
        String validated = handler.validate(raw);
        return parser.extract(validated, attributeName);
    }
}
