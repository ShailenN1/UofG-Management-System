# UofG Management System (Java, JavaFX)

A desktop app that models how a university tracks students, courses, and enrolment. Log in as a **student** to browse and enroll in courses, or as an **administrator** to manage the records behind them. Built with Java and JavaFX as a team project in a group of 6.

![Admin course dashboard](screenshots/admin-course-dashboard.png)

## At a glance

| | |
|---|---|
| **Language** | Java |
| **UI** | JavaFX with FXML layouts |
| **Build tool** | Maven (wrapper included) |
| **IDE** | IntelliJ IDEA |
| **Team** | 6 students, collaborating through GitHub forks, pull requests, and merges |

## What it does

The app has two roles, and each one sees a different set of screens after logging in.

| Role | What they can do |
|---|---|
| **Student** | Browse courses and subjects, enroll in courses, see their enrolment details, and view or edit their profile |
| **Administrator** | Manage students, faculty, courses, subjects, and enrolment; add or edit courses; update student grades and academic information; manage events |

Both roles can see course capacity as it changes, which helps avoid over-enrollment.

## How the app is organized

Each screen is a pair of files: an **FXML file** describing the layout, and a **controller class** holding the logic behind it. A login screen sends each user to the dashboard for their role, and each dashboard opens the management screens that role is allowed to use.

| Area | Controller examples |
|---|---|
| Login and navigation | `LoginApp`, `LoginController`, `UserDashboardController`, `AdminDashboardController` |
| People | `StudentManagementController`, `FacultyManagementController` |
| Courses and subjects | `CourseDashboardController`, `AddEditCourseController`, `SubjectManagementController` |
| Enrolment | `EnrollmentManagementControllerUser`, `EnrollmentManagementControllerAdmin` |
| Other | `EventManagementController` |

Keeping administrator and student screens in separate controllers means the admin tools never mix into the student experience.

## Screenshots

**Admin course dashboard.** Admins see every course section with its capacity, lecture time, and exam details, and can add, edit, or delete courses.

![Admin course dashboard](screenshots/admin-course-dashboard.png)

**Add and edit a course.** The same form is used to create a new course or update an existing one, covering name, code, section, professor, lecture time, location, capacity, exam details, and assigned faculty.

![Add course form](screenshots/add-course.png)
![Edit course form](screenshots/edit-course.png)

**Admin enrollment management.** Choose a course from the dropdown to see its enrolled and waitlisted students, then enroll a student, assign faculty, or drop a student.

![Admin enrollment management](screenshots/admin-enrollment.png)

**Student course dashboard.** Students see the same course list, but the admin-only buttons (Add, Edit, Delete, Enroll Admin) are disabled. A student selects a course, clicks **Enroll Student** to see the course details, then confirms by entering their name.

![Student course dashboard](screenshots/student-course-dashboard.png)

## Run it yourself

You'll need a JDK, and JavaFX available through Maven or your IDE.

```bash
git clone https://github.com/ShailenN1/UofG-Management-System.git
cd UofG-Management-System
```

Then:

1. Open the project in IntelliJ IDEA and let Maven download the dependencies.
2. Open `LoginApp.java`. This is the main class, so the app has to be started from this file.
3. Run `LoginApp`. The login screen opens, and from there you can sign in as a student or an administrator.

### Demo accounts

These are sample accounts included for testing:

| Role | Email | Password |
|---|---|---|
| Student | `lee@example.edu` | `default123` |
| Administrator | `turing@university.edu` | `default123` |

## My part in the project

I worked on the course side of the app:

- Built the **course dashboard** for both roles (`CourseDashboardController`), with a table of all course sections and role-based button access: admins get the full toolset, while students see the admin-only buttons disabled
- Implemented the admin **Add, Edit, and Delete** course functions, including the form for entering course name, code, section, professor, lecture time, location, capacity, exam details, and faculty
- Built the **Enroll Student** and **Enroll Admin** screens: a student selects a course, views its details, confirms enrollment by entering their name, and gets a success message, while admins manage enrolled and waitlisted students for each course

## What I took away from it

- Structuring a larger Java program across many files instead of one assignment
- Building JavaFX interfaces and wiring FXML views to controller classes
- Splitting one application into role-based experiences
- Working in a team with Git forks, pull requests, and merges
- Keeping code modular so several people can work on it at once

## Known limitations and next steps

This was a course project, so some parts are simplified. Things I'd improve with more time:

- Stronger login security
- A real database in place of local data files
- More input validation and clearer error messages
- Automated tests
- A cleaner, more consistent UI

## Note

This is a student project made for learning. It is not an official University of Guelph application and is not affiliated with or endorsed by the university.
