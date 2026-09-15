package decorator;

public class EncryptedPrinter extends PrinterDecorator {
    public EncryptedPrinter(Printer printer) {
        super(printer);
    }

    @Override
    public void print(String text) {
        String encryptedText = encrypt(text);
        super.print(encryptedText);
    }

    private String encrypt(String text) {
        // Simple cipher - move forward for 3 letters in the alphabet
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                // c-'a' convert to number, +3 positions, %26 wrap around, +'a' convert back to letter
                sb.append((char) ((c - 'A' + 3) % 26 + 'A'));
            } else if (Character.isLowerCase(c)) {
                sb.append((char) ((c - 'a' + 3) % 26 + 'a'));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
