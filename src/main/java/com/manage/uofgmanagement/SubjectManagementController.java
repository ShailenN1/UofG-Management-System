package com.manage.uofgmanagement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SubjectManagementController {

    // TableView to display subjects and their details
    @FXML private TableView<Subject> subjectTable;
    @FXML private TableColumn<Subject, String> subjectNameColumn;
    @FXML private TableColumn<Subject, String> subjectCodeColumn;
    @FXML private TableColumn<Subject, String> departmentColumn;
    @FXML private TableColumn<Subject, Integer> creditsColumn;
    @FXML private TableColumn<Subject, String> semesterColumn;
    @FXML private TableColumn<Subject, String> instructorColumn;

    // ObservableList to hold the subjects being displayed
    private final ObservableList<Subject> subjectList = FXCollections.observableArrayList();

    // Initializes the controller and binds the columns to the subject's properties
    @FXML
    private void initialize() {
        // Set up the columns to display subject attributes
        subjectNameColumn.setCellValueFactory(new PropertyValueFactory<>("subjectName"));
        subjectCodeColumn.setCellValueFactory(new PropertyValueFactory<>("subjectCode"));
        departmentColumn.setCellValueFactory(new PropertyValueFactory<>("department"));
        creditsColumn.setCellValueFactory(new PropertyValueFactory<>("credits"));
        semesterColumn.setCellValueFactory(new PropertyValueFactory<>("semester"));
        instructorColumn.setCellValueFactory(new PropertyValueFactory<>("instructor"));

        // Dummy data added to the subject list (for testing purposes)
        subjectList.addAll(
                new Subject("Algorithms", "CS201", "CS", 4, "Fall", "Dr. Smith"),
                new Subject("Databases", "CS301", "CS", 3, "Winter", "Dr. Johnson")
        );
        // Bind the TableView to the observable list so it displays the subjects
        subjectTable.setItems(subjectList);
    }

    // Handles adding a new subject to the list
    @FXML
    private void handleAddSubject() {
        // Create a new Subject with dummy data and add it to the subject list
        Subject newSubject = new Subject("New Subject", "CODE123", "Dept", 3, "Semester", "Instructor");
        subjectList.add(newSubject);  // Add the new subject to the observable list
    }

    // Handles editing an existing subject
    @FXML
    private void handleEditSubject() {
        // Get the selected subject from the TableView
        Subject selected = subjectTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("No subject selected", "Please select a subject to edit.");
            return;  // Exit if no subject is selected
        }

        // Create a new Stage (window) to edit the selected subject
        Stage editStage = new Stage();
        VBox vbox = new VBox(10);  // Create a VBox layout with 10px spacing
        vbox.setStyle("-fx-padding: 20;");  // Add padding to the VBox layout

        // Create text fields pre-filled with the selected subject's data
        TextField nameField = new TextField(selected.getSubjectName());
        TextField codeField = new TextField(selected.getSubjectCode());
        TextField deptField = new TextField(selected.getDepartment());
        TextField creditsField = new TextField(String.valueOf(selected.getCredits()));
        TextField semesterField = new TextField(selected.getSemester());
        TextField instructorField = new TextField(selected.getInstructor());

        // Create a button to save the changes
        Button saveButton = new Button("Save Changes");
        saveButton.setOnAction(e -> {
            try {
                // Update the subject with the new values from the text fields
                selected.setSubjectName(nameField.getText());
                selected.setSubjectCode(codeField.getText());
                selected.setDepartment(deptField.getText());
                selected.setCredits(Integer.parseInt(creditsField.getText()));  // Handle credits as an integer
                selected.setSemester(semesterField.getText());
                selected.setInstructor(instructorField.getText());

                // Refresh the table to reflect the changes
                subjectTable.refresh();
                editStage.close();  // Close the edit window
            } catch (NumberFormatException ex) {
                showAlert("Invalid input", "Credits must be a number.");  // Show an error if credits are not a number
            }
        });

        // Add all components to the VBox layout (labels, text fields, save button)
        vbox.getChildren().addAll(
                new Label("Subject Name:"), nameField,
                new Label("Subject Code:"), codeField,
                new Label("Department:"), deptField,
                new Label("Credits:"), creditsField,
                new Label("Semester:"), semesterField,
                new Label("Instructor:"), instructorField,
                saveButton
        );

        // Set up the scene for the new window (edit stage) and show it
        Scene scene = new Scene(vbox, 350, 450);
        editStage.setScene(scene);
        editStage.setTitle("Edit Subject");
        editStage.show();
    }

    // Handles deleting a selected subject from the list
    @FXML
    private void handleDeleteSubject() {
        // Get the selected subject from the TableView
        Subject selected = subjectTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            subjectList.remove(selected);  // Remove the selected subject from the list
        } else {
            showAlert("No subject selected", "Please select a subject to delete.");  // Alert if no subject is selected
        }
    }

    // Displays details of a selected subject in an alert box
    @FXML
    private void handleViewSubjectDetails() {
        // Get the selected subject from the TableView
        Subject selected = subjectTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            // Format the subject details into a string for display
            String details = String.format(
                    "Subject: %s\nCode: %s\nDepartment: %s\nCredits: %d\nSemester: %s\nInstructor: %s",
                    selected.getSubjectName(), selected.getSubjectCode(), selected.getDepartment(),
                    selected.getCredits(), selected.getSemester(), selected.getInstructor()
            );
            showAlert("Subject Details", details);  // Show the formatted details in an alert
        } else {
            showAlert("No subject selected", "Please select a subject to view details.");
        }
    }

    // Utility function to show an alert with a specific title and content
    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);  // Create an informational alert
        alert.setTitle(title);  // Set the alert's title
        alert.setHeaderText(null);  // No header for the alert
        alert.setContentText(content);  // Set the alert's content text
        alert.showAndWait();  // Show the alert and wait for the user to close it
    }
}
