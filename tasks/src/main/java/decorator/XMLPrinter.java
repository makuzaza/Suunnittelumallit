package decorator;

public class XMLPrinter extends PrinterDecorator {
    public XMLPrinter(Printer printer) {
        super(printer);
    }
    @Override
    public void print(String text) {
        text = "<message>" + text + "</message>";
        super.print(text);
    }
}
