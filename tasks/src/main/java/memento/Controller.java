package memento;

import java.util.ArrayList;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Controller {
    private Model model;
    private Gui gui;
    private ObservableList<IMemento> history;
    private List<IMemento> redoHistory;

    public Controller(Gui gui) {
        this.model = new Model();
        this.gui = gui;
        this.history = FXCollections.observableArrayList();
        this.redoHistory = new ArrayList<>();
    }

    public ObservableList<IMemento> getHistory() {
        return history;
    }

    public void restoreFromHistory(IMemento memento) {
        model.restoreState(memento);
        gui.updateGui();
    }

    public void setOption(int optionNumber, int choice) {
        saveToHistory();
        model.setOption(optionNumber, choice);
    }

    public int getOption(int optionNumber) {
        return model.getOption(optionNumber);
    }

    public void setIsSelected(boolean isSelected) {
        saveToHistory();
        model.setIsSelected(isSelected);
    }

    public boolean getIsSelected() {
        return model.getIsSelected();
    }

    public void undo() {
        if (!history.isEmpty()) {
            redoHistory.add(model.createMemento());
            IMemento previousState = history.remove(history.size() - 1);
            model.restoreState(previousState);
            gui.updateGui();
            System.out.println("Undo performed");
            printHistory();
        }
    }

    public void redo() {
        if (!redoHistory.isEmpty()) {
            history.add(model.createMemento());
            IMemento nextState = redoHistory.remove(redoHistory.size() - 1);
            model.restoreState(nextState);
            gui.updateGui();
            System.out.println("Redo performed");
            printHistory();
        }
    }

    private void saveToHistory() {
        IMemento currentState = model.createMemento();
        history.add(currentState);
        redoHistory.clear();
        printHistory();
    }

    private void printHistory() {
        System.out.print("history: [");
        for (int i = 0; i < history.size(); i++) {
            System.out.print(history.get(i).getStateDescription());
            if (i < history.size() - 1) System.out.print(", ");
        }
        System.out.println("]  redoHistory size: " + redoHistory.size());
    }
}