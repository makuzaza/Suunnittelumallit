package mediator;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.List;

public class ChatWindow extends Stage {

    private ChatController controller;
    private TextArea messageArea;
    private TextField messageField;
    private ChoiceBox<String> recipientBox;

    public ChatWindow(ChatController controller, List<String> otherUsers) {
        this.controller = controller;
        controller.setWindow(this);

        setTitle(controller.getUsername());

        messageArea = new TextArea();
        messageArea.setEditable(false);
        messageArea.setPrefHeight(300);

        recipientBox = new ChoiceBox<>(FXCollections.observableArrayList(otherUsers));
        recipientBox.getSelectionModel().selectFirst();

        messageField = new TextField();
        messageField.setPromptText("Type a message...");
        messageField.setPrefWidth(200);

        Button sendButton = new Button("Send");
        sendButton.setOnAction(e -> sendMessage());
        messageField.setOnAction(e -> sendMessage());

        HBox inputRow = new HBox(8, new Label("To:"), recipientBox, messageField, sendButton);
        inputRow.setAlignment(javafx.geometry.Pos.CENTER_LEFT);

        VBox root = new VBox(10, messageArea, inputRow);
        root.setPadding(new Insets(10));

        setScene(new Scene(root, 420, 380));
    }

    private void sendMessage() {
        String to = recipientBox.getValue();
        String text = messageField.getText().trim();
        if (to != null && !text.isEmpty()) {
            messageArea.appendText("To " + to + ": " + text + "\n");
            controller.sendMessage(to, text);
            messageField.clear();
        }
    }

    public void showMessage(String from, String message) {
        messageArea.appendText("From " + from + ": " + message + "\n");
    }
}
