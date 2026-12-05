package facade;

import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;

class JsonParser {
    String extract(String json, String attribute) throws IllegalArgumentException {
        try {
            org.json.simple.parser.JSONParser parser = new org.json.simple.parser.JSONParser();
            JSONObject obj = (JSONObject) parser.parse(json);
            Object value = obj.get(attribute);
            if (value == null) {
                throw new IllegalArgumentException("Attribute not found: " + attribute);
            }
            return value.toString();
        } catch (ParseException e) {
            throw new IllegalArgumentException("Failed to parse JSON: " + e.getMessage());
        }
    }
}
