package com.manage.uofgmanagement;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class UserDashboardController implements Initializable {

    // Only the buttons that remain from the updated FXML:
    @FXML
    private Button viewProfileButton;

    @FXML
    private Button viewSubjectsButton;

    @FXML
    private Button viewCoursesButton;

    // These buttons have been repurposed:
    // "View Assignments" is now "View Students"
    @FXML
    private Button viewAssignmentsButton;
    // "Submit Assignment" is now "View Faculty"
    @FXML
    private Button submitAssignmentButton;

    @FXML
    private Button logoutButton2;

    private boolean isAdmin = false; // Default: Regular user

    // Method to set admin status
    public void setAdmin(boolean isAdmin) {
        this.isAdmin = isAdmin;
        System.out.println("User Dashboard - Admin status set to: " + isAdmin);
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Set up button event handlers
        viewProfileButton.setOnAction(this::handleViewProfile);
        viewSubjectsButton.setOnAction(this::handleViewSubjects);
        viewCoursesButton.setOnAction(this::handleViewCourses);
        viewAssignmentsButton.setOnAction(this::handleViewStudents);
        submitAssignmentButton.setOnAction(this::handleViewFaculty);
        logoutButton2.setOnAction(this::handleLogout2);
    }

    private void handleViewProfile(ActionEvent event) {
        System.out.println("View Profile button clicked.");
        //System.out.println(EditProfile.getEmail());
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/StudentManagementUser.fxml"));
            Parent root = loader.load();
            Stage profileStage = new Stage();
            profileStage.setScene(new Scene(root));
            profileStage.setTitle("Student Profile");
            profileStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleViewSubjects(ActionEvent event) {
        System.out.println("View Subjects button clicked.");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ViewSubjects.fxml"));
            Parent root = loader.load();
            Stage subjectStage = new Stage();
            subjectStage.setScene(new Scene(root));
            subjectStage.setTitle("Subject View");
            subjectStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void handleViewCourses(ActionEvent event) {
        System.out.println("View Courses button clicked.");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/CourseDashboard.fxml"));
            Parent root = loader.load();

            // Get the CourseDashboard controller and pass admin status
            CourseDashboardController controller = loader.getController();
            controller.setAdmin(isAdmin);

            Stage courseViewStage = new Stage();
            courseViewStage.setTitle("Course Dashboard");
            courseViewStage.setScene(new Scene(root));
            courseViewStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Renamed method: previously "handleViewAssignments"
    private void handleViewStudents(ActionEvent event) {
        System.out.println("View Students button clicked.");
        // TODO: Implement functionality to view students
    }

    // Renamed method: previously "handleSubmitAssignment"
    private void handleViewFaculty(ActionEvent event) {
        System.out.println("View Faculty button clicked.");
        // TODO: Implement functionality to view faculty
    }

    @FXML
    private void handleLogout2(ActionEvent event) {
        try {
            // Close the current user dashboard window
            Stage currentStage = (Stage) logoutButton2.getScene().getWindow();
            currentStage.close();

            // Load the login window
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Login.fxml"));
            Parent root = loader.load();
            Stage loginStage = new Stage();
            loginStage.setScene(new Scene(root));
            loginStage.setTitle("Login");
            loginStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
