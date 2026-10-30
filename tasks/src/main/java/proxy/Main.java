package proxy;

import java.time.LocalDate;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // unprotected documents - accessible by anyone
        library.addDocument("DOC001", LocalDate.of(2024, 1, 15), "Annual financial summary.");
        library.addDocument("DOC002", LocalDate.of(2024, 3, 10), "Office hours updated.");

        // protected documents - only listed users can read the content
        library.addProtectedDocument("DOC003", LocalDate.of(2024, 6, 1), "Employee salary details.", List.of("alice", "admin"));
        library.addProtectedDocument("DOC004", LocalDate.of(2024, 9, 20), "Roadmap for product X", List.of("bob", "admin"));

        User alice   = new User("alice");
        User bob     = new User("bob");
        User charlie = new User("charlie");

        IDocument doc1 = library.getDocument("DOC001");
        IDocument doc2 = library.getDocument("DOC002");
        IDocument doc3 = library.getDocument("DOC003");
        IDocument doc4 = library.getDocument("DOC004");

        // creation dates are always public, no access check involved
        System.out.println("DOC003 created: " + doc3.getCreationDate());
        System.out.println("DOC004 created: " + doc4.getCreationDate());

        // unprotected documents - no proxy, content returned directly
        System.out.println(doc1.getId() + " content for " + charlie.getUsername() + ": " + doc1.getContent(charlie));
        System.out.println(doc2.getId() + " content for " + alice.getUsername() + ": " + doc2.getContent(alice));

        // protected document - alice is allowed, proxy forwards the request to Document
        tryAccess(doc3, alice);

        // protected document - bob is allowed for DOC004
        tryAccess(doc4, bob);

        // protected document - bob is NOT allowed for DOC003, proxy throws AccessDeniedException
        tryAccess(doc3, bob);

        // protected document - charlie is NOT allowed for DOC004
        tryAccess(doc4, charlie);
    }

    private static void tryAccess(IDocument doc, User user) {
        try {
            System.out.println(doc.getId() + " content for " + user.getUsername() + ": " + doc.getContent(user));
        } catch (DocumentProxy.AccessDeniedException e) {
            System.out.println(e.getMessage());
        }
    }
}
