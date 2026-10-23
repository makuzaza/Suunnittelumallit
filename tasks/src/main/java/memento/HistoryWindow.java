package memento;

import javafx.scene.Scene;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class HistoryWindow {
    private final Stage stage;

    public HistoryWindow(Controller controller) {
        ListView<IMemento> listView = new ListView<>(controller.getHistory());

        listView.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(IMemento item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getLabel());
            }
        });

        listView.setOnMouseClicked(event -> {
            IMemento selected = listView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                controller.restoreFromHistory(selected);
            }
        });

        stage = new Stage();
        stage.setTitle("History");
        stage.setScene(new Scene(listView, 250, 300));
    }

    public void show() {
        stage.show();
    }
}
