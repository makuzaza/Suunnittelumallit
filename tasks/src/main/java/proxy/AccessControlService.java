package proxy;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class AccessControlService {
    private static final AccessControlService instance = new AccessControlService();
    private final Map<String, Set<String>> rules = new HashMap<>();

    private AccessControlService() {}

    public static AccessControlService getInstance() { return instance; }

    public void grantAccess(String documentId, String username) {
        rules.computeIfAbsent(documentId, k -> new HashSet<>()).add(username);
    }

    public boolean isAllowed(String documentId, String username) {
        Set<String> allowed = rules.get(documentId);
        return allowed != null && allowed.contains(username);
    }
}
