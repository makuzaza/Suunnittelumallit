package visitor;

import java.util.ArrayList;
import java.util.List;

public class SearchVisitor implements FileSystemVisitor {
    private String extension;
    private List<String> results = new ArrayList<>();

    public SearchVisitor(String extension) {
        this.extension = extension;
    }

    @Override
    public void visit(File file) {
        if (file.getName().endsWith(extension)) {
            results.add(file.getName());
        }
    }

    @Override
    public void visit(Directory directory) {
        // no action needed for directories
    }

    public List<String> getResults() { return results; }
}
