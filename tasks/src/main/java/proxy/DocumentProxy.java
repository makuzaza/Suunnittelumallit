package proxy;

import java.time.LocalDate;

public class DocumentProxy implements IDocument {

    public static class AccessDeniedException extends RuntimeException {
        public AccessDeniedException(String message) { super(message); }
    }

    private final String id;
    private final LocalDate creationDate;
    private final Document document;

    DocumentProxy(String id, LocalDate creationDate, Document document) {
        this.id = id;
        this.creationDate = creationDate;
        this.document = document;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public LocalDate getCreationDate() {
        return creationDate;
    }

    @Override
    public String getContent(User user) {
        if (!AccessControlService.getInstance().isAllowed(id, user.getUsername()))
            throw new AccessDeniedException("Access denied: '" + user.getUsername() + "' cannot access '" + id + "'");
        return document.getContent(user);
    }
}
