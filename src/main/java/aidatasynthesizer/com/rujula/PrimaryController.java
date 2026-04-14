package aidatasynthesizer.com.rujula;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.Connection;
import java.sql.Statement;

public class PrimaryController {

@FXML private TextField urlField;
@FXML private TextField usernameField;
@FXML private PasswordField passwordField;
@FXML private TextField rowsField;
@FXML private TextArea outputArea;
@FXML private TextArea promptField;
@FXML private ProgressBar progressBar;

private DatabaseService databaseService = new DatabaseService();
private SyntheticDataService generator = new SyntheticDataService();

@FXML
public void handleConnect() {

    boolean connected = databaseService.connect(
            urlField.getText(),
            usernameField.getText(),
            passwordField.getText()
    );

    if (connected)
        outputArea.appendText("Database connected\n");
    else
        outputArea.appendText("Connection failed\n");
}

@FXML
public void handleGenerate() {

    try {

        Connection conn = databaseService.getConnection();

        if (conn == null) {
            outputArea.appendText("Connect DB first\n");
            return;
        }

        progressBar.setProgress(-1);

        String prompt = promptField.getText();

        int rows = getRows(prompt);

        String tableName = generator.detectTable(conn, prompt);

        outputArea.appendText("\nAI Processing...\n");
        outputArea.appendText("Prompt: " + prompt + "\n");
        outputArea.appendText("Table: " + tableName + "\n");
        outputArea.appendText("Rows: " + rows + "\n");

        Statement stmt = conn.createStatement();

        stmt.execute("SET FOREIGN_KEY_CHECKS = 0");

        //stmt.execute("TRUNCATE TABLE " + tableName);

        stmt.execute("SET FOREIGN_KEY_CHECKS = 1");

        generator.insertIntoTable(conn, tableName, rows);

        outputArea.appendText("Data generated successfully\n");

        progressBar.setProgress(1);

    } catch (Exception e) {
        e.printStackTrace();
        outputArea.appendText("Error: " + e.getMessage() + "\n");
    }
}

private int getRows(String prompt) {

    if (prompt != null) {
        String[] words = prompt.split(" ");
        for (String w : words) {
            try {
                return Integer.parseInt(w); 
            } catch (Exception ignored) {}
        }
    }

    try {
        String text = rowsField.getText();
        if (text != null && !text.trim().isEmpty()) {
            return Integer.parseInt(text.trim());
        }
    } catch (Exception ignored) {}

    return 5; 
}

}
