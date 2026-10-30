package visitor;

public class Main {
    public static void main(String[] args) {
        // build a directory structure
        Directory root = new Directory("root");

        Directory documents = new Directory("documents");
        documents.add(new File("report.pdf", 2.5));
        documents.add(new File("notes.txt", 0.1));
        documents.add(new File("budget.xlsx", 1.2));

        Directory images = new Directory("images");
        images.add(new File("photo1.jpg", 3.4));
        images.add(new File("photo2.jpg", 4.1));
        images.add(new File("diagram.png", 0.8));

        root.add(documents);
        root.add(images);
        root.add(new File("readme.txt", 0.05));

        // calculate total size of all files
        SizeCalculatorVisitor sizeCalculator = new SizeCalculatorVisitor();
        root.accept(sizeCalculator);
        System.out.println("Total size: " + sizeCalculator.getTotalSize() + " MB");

        // search for .txt files
        SearchVisitor searchVisitor = new SearchVisitor(".txt");
        root.accept(searchVisitor);
        System.out.println("TXT files found: " + searchVisitor.getResults());
    }
}
