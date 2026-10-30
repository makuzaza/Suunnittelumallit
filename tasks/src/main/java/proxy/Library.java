package proxy;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private final Map<String, IDocument> documents = new HashMap<>();

    public void addDocument(String id, LocalDate date, String content) {
        documents.put(id, new Document(id, date, content));
    }

    public void addProtectedDocument(String id, LocalDate date, String content, List<String> allowedUsers) {
        allowedUsers.forEach(u -> AccessControlService.getInstance().grantAccess(id, u));
        documents.put(id, new DocumentProxy(id, date, new Document(id, date, content)));
    }

    public IDocument getDocument(String id) { return documents.get(id); }
}
