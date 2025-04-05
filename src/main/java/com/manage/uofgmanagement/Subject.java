package com.manage.uofgmanagement; // This defines the package where this class is located

// This class models a university subject with all its core attributes
public class Subject {

    // Fields that describe a subject
    private String subjectName;     // Name of the subject (e.g., Algorithms)
    private String subjectCode;     // Unique subject code (e.g., CS201)
    private String department;      // Department offering the subject (e.g., CS)
    private int credits;            // Number of credits the subject is worth
    private String semester;        // Semester in which the subject is taught
    private String instructor;      // Name of the instructor teaching the subject

    // Constructor: used to create a new Subject object with all details filled in
    public Subject(String subjectName, String subjectCode, String department, int credits, String semester, String instructor) {
        this.subjectName = subjectName;
        this.subjectCode = subjectCode;
        this.department = department;
        this.credits = credits;
        this.semester = semester;
        this.instructor = instructor;
    }

    // Getters and setters: these allow other classes to access or modify the fields
    // They are especially useful for JavaFX TableView to display or edit data

    public String getSubjectName() {
        return subjectName; // Returns the subject name
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName; // Updates the subject name
    }

    public String getSubjectCode() {
        return subjectCode; // Returns the subject code
    }

    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode; // Updates the subject code
    }

    public String getDepartment() {
        return department; // Returns the department name
    }

    public void setDepartment(String department) {
        this.department = department; // Updates the department name
    }

    public int getCredits() {
        return credits; // Returns the number of credits
    }

    public void setCredits(int credits) {
        this.credits = credits; // Updates the number of credits
    }

    public String getSemester() {
        return semester; // Returns the semester
    }

    public void setSemester(String semester) {
        this.semester = semester; // Updates the semester
    }

    public String getInstructor() {
        return instructor; // Returns the instructor's name
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor; // Updates the instructor's name
    }
}
