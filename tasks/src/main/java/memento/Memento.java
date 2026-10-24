package memento;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Memento implements IMemento {
    private int[] options;
    private boolean isSelected;
    private final LocalDateTime timestamp;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public Memento(int[] options, boolean isSelected) {
        this.options = options.clone();
        this.isSelected = isSelected;
        this.timestamp = LocalDateTime.now();
        System.out.println("Memento created");
    }

    public int[] getOptions() {
        return options;
    }

    public boolean isSelected() {
        return isSelected;
    }

    private static final String[] COLOR_NAMES = {"Red", "Blue", "Yellow"};

    @Override
    public String getLabel() {
        return "Saved at " + timestamp.format(FORMATTER);
    }

    @Override
    public String getStateDescription() {
        return "[" + COLOR_NAMES[options[0]] + ", " + COLOR_NAMES[options[1]] + ", " + COLOR_NAMES[options[2]] + "]";
    }
}