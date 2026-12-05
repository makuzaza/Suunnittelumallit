package facade;

import java.io.IOException;

class ResponseHandler {
    String validate(String response) throws IOException {
        if (response == null || response.isBlank()) {
            throw new IOException("Empty response received");
        }
        return response;
    }
}
