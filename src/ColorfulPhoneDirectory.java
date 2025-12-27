import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ColorfulPhoneDirectory extends Application {

    @Override
    public void start(Stage stage) {
        // Ensure database table exists
        DatabaseHelper.createTable();

        // UI Components
        TextField nameField = new TextField();
        nameField.setPromptText("Enter name");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Enter phone number");

        TextField emailField = new TextField();
        emailField.setPromptText("Enter email");

        TextField addressField = new TextField();
        addressField.setPromptText("Enter address");

        TextField searchField = new TextField();
        searchField.setPromptText("Search by name");

        TextArea displayArea = new TextArea();
        displayArea.setEditable(false);

        Button addButton = new Button("➕ Add Contact");
        Button searchButton = new Button("🔍 Search");
        Button showAllButton = new Button("📋 Show All");
        Button updateButton = new Button("✏️ Update Contact");
        Button deleteButton = new Button("🗑️ Delete Contact");

        // Layout
        VBox inputBox = new VBox(10,
                new Label("Name:"), nameField,
                new Label("Phone:"), phoneField,
                new Label("Email:"), emailField,
                new Label("Address:"), addressField,
                addButton,
                new Label("Search:"), searchField,
                searchButton,
                showAllButton,
                new Label("Contacts:"), displayArea
        );

        inputBox.getChildren().addAll(updateButton, deleteButton);

        inputBox.setPadding(new Insets(15));
        inputBox.setStyle("-fx-background-color: linear-gradient(to bottom, #f8f9fa, #e0e0e0); " +
                "-fx-font-family: 'Segoe UI'; -fx-font-size: 14px; -fx-border-radius: 10; -fx-background-radius: 10;");

        // Button Styling
        addButton.setStyle("-fx-background-color: #26a69a; -fx-text-fill: white; -fx-font-weight: bold;");
        searchButton.setStyle("-fx-background-color: #42a5f5; -fx-text-fill: white; -fx-font-weight: bold;");
        showAllButton.setStyle("-fx-background-color: #9c27b0; -fx-text-fill: white; -fx-font-weight: bold;");
        updateButton.setStyle("-fx-background-color: #ffb300; -fx-text-fill: white; -fx-font-weight: bold;");
        deleteButton.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-font-weight: bold;");

        // Add contact action
        addButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String address = addressField.getText().trim();

            if (!name.isEmpty() && !phone.isEmpty()) {
                boolean success = ContactDAO.insert(name, phone, email, address);
                if (success) {
                    displayArea.appendText("📞 " + name + " → " + phone + "\n📧 " + email + "\n🏠 " + address + "\n\n");
                    nameField.clear();
                    phoneField.clear();
                    emailField.clear();
                    addressField.clear();
                } else {
                    showAlert(Alert.AlertType.ERROR, "Insert Failed", "Contact with this name might already exist.");
                }
            } else {
                showAlert(Alert.AlertType.WARNING, "Input Missing", "Name and Phone are required.");
            }
        });

        // Search contact action
        searchButton.setOnAction(e -> {
            String name = searchField.getText().trim();
            if (!name.isEmpty()) {
                Contact contact = ContactDAO.searchContact(name);
                if (contact != null) {
                    nameField.setText(contact.getName());
                    phoneField.setText(contact.getPhone());
                    emailField.setText(contact.getEmail());
                    addressField.setText(contact.getAddress());
                    showAlert(Alert.AlertType.INFORMATION, "Contact Found ✅", "Contact loaded into fields for editing.");
                } else {
                    showAlert(Alert.AlertType.WARNING, "Oops ❌", "Contact not found.");
                }
            } else {
                showAlert(Alert.AlertType.WARNING, "Input Missing", "Please enter a name to search.");
            }
        });

        // Show all contacts action
        showAllButton.setOnAction(e -> {
            displayArea.clear();
            for (String contact : ContactDAO.getAllContacts()) {
                displayArea.appendText(contact + "\n");
            }
        });

        // Update contact action
        updateButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String address = addressField.getText().trim();

            if (!name.isEmpty()) {
                boolean success = ContactDAO.update(name, phone, email, address);
                if (success) {
                    showAlert(Alert.AlertType.INFORMATION, "Update ✅", "Contact updated successfully.");
                    showAllButton.fire();
                } else {
                    showAlert(Alert.AlertType.WARNING, "Update ❌", "Contact not found or update failed.");
                }
            } else {
                showAlert(Alert.AlertType.WARNING, "Missing Name ❗", "Please enter the contact name to update.");
            }
        });

        // Delete contact action
        deleteButton.setOnAction(e -> {
            String name = nameField.getText().trim();

            if (!name.isEmpty()) {
                boolean success = ContactDAO.delete(name);
                if (success) {
                    showAlert(Alert.AlertType.INFORMATION, "Delete ✅", "Contact deleted successfully.");
                    showAllButton.fire();
                    nameField.clear();
                    phoneField.clear();
                    emailField.clear();
                    addressField.clear();
                } else {
                    showAlert(Alert.AlertType.WARNING, "Delete ❌", "Contact not found or delete failed.");
                }
            } else {
                showAlert(Alert.AlertType.WARNING, "Missing Name ❗", "Please enter the contact name to delete.");
            }
        });

        Scene scene = new Scene(inputBox, 420, 600);
        stage.setTitle("📒 Colorful Phone Directory");
        stage.setScene(scene);
        stage.show();
    }

    private void showAlert(Alert.AlertType type, String header, String msg) {
        Alert alert = new Alert(type);
        alert.setHeaderText(header);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
