import java.util.*;

public class FinalProject {


    class Student {

        int ID, totalCreditHours;
        String name, eMail, idCheck;
        double GPA, totalPoints;
        String[] courses;
        double[] degrees;


        public int getID() {
            return ID;
        }


        public String getName() {
            return name;
        }


        public String getMail() {
            return eMail;
        }


        public double getGPA() {
            return GPA;
        }

        public String[] getCourses() {
            return courses;
        }

        public double[] getDegrees() {
            return degrees;
        }


        public void setID(int ID) {

            // I changed the ID to 1 to make the checking faster, change it back to 9 once ur done
            string idCheck = String.valueOf(ID);
            if (idCheck.length() != 9) {
                throw new IllegalArgumentException("Error! The ID must be exactly 9 digits!");
                break;
            }

            this.ID = ID;
        }


        public void setName(String name) {

            // I have to write the name.trim.empty thing because when you write in the input.nextLine scanner,
            // it actually just returns nothing, and not null. so we write the trim.empty to REALLY check if it
            // is empty or not.
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Error! You must input a name. Please try again after you run the program.");
            }

            this.name = name;
        }


        public void setMail(String eMail) {

            if (eMail == null || !eMail.contains("@student.um.edu.sa")) {
                throw new IllegalArgumentException("Error! The Email you inputted did not contain an '@student.um.edu.sa'. Please try again.");
            }


            this.eMail = eMail;
        }


        public void setGPA(double GPA) {

            if (GPA >= 0 || GPA <= 4) {
                throw new IllegalArgumentException("I'm sorry, but the inputs you had does not fit the GPA criteria. It is from 0 to 4. Please try again:");
            }

            this.GPA = GPA;
        }


        public void setCourses(String[] courses) {
            this.courses = courses;
        }


        public void setDegrees(double[] degrees) {
            this.degrees = degrees;
        }

        public void addCourse(String course) {

            if (course == null || course.isEmpty()) {
                throw new IllegalArgumentException("Course cannot be null or empty");
            }

            String[] newCourses = new String[courses.length + 1];

            System.arraycopy(courses, 0, newCourses, 0, courses.length);
            newCourses[courses.length] = course;
            this.courses = newCourses;
        }


        public void addDegree(double degree) {

            if (degree < 0 || degree > 100) {
                throw new IllegalArgumentException("Degree cannot be null or empty");
            }

            double[] newDegrees = new double[degrees.length + 1];

            System.arraycopy(degrees, 0, newDegrees, 0, degrees.length);
            newDegrees[degrees.length] = degree;
            this.degrees = newDegrees;
        }


        public void displayDegrees() {

            if (degrees == null || degrees.length == 0) {
                System.out.println("No degrees available.");
                return;
            }

            System.out.println("All degrees: ");
            for (double degree : degrees) {
                System.out.println(degree);
            }

        }


        public void displayDegree(int index) {

            if (degrees == null || index < 0 || index >= degrees.length) {
                throw new IllegalArgumentException("Invalid index.");
            }

            System.out.println("Degree at index " + index + ": " + degrees[index]);
        }


        private double calculatePoints(double degree) {
            if (degree >= 95 && degree <= 100) {
                return 12.0;
            } else if (degree >= 90 && degree <= 94) {
                return 10.5;
            } else if (degree >= 85 && degree <= 89) {
                return 9.0;
            } else if (degree >= 80 && degree <= 84) {
                return 7.5;
            } else if (degree >= 75 && degree <= 79) {
                return 6.0;
            } else if (degree >= 70 && degree <= 74) {
                return 4.5;
            } else if (degree >= 65 && degree <= 69) {
                return 3.0;
            } else if (degree >= 60 && degree <= 64) {
                return 1.5;
            } else {
                return 0.0;
            }
        }

        public void calculateGPA() {
            if (degrees == null || degrees.length == 0) {
                throw new IllegalArgumentException("No degrees available to calculate GPA.");
            }


            totalPoints = 0;
            for (double degree : degrees) {
                totalPoints += calculatePoints(degree);
                totalCreditHours += 3;
            }

            this.GPA = totalPoints / totalCreditHours;
        }


        public void printDegree() {

            if (degrees == null || degrees.length == 0) {
                System.out.println("No degrees available.");
                return;
            }

        }


        public void printStudentDetails() {

            System.out.print("\nStudent ID: " + ID);
            System.out.print("  ||   Name: " + name);
            System.out.printf("  ||   GPA: %.2f", GPA);
            System.out.println("  ||   Email: " + eMail);
            System.out.println("Courses: ");

            if (courses != null) {
                for (String course : courses) {
                    System.out.println(course + ", ");
                }
            }
            System.out.println("Degrees: ");
            if (degrees != null) {
                for (double degree : degrees) {
                    System.out.println(degree + ", ");
                }
            }
        }

    }

    class InternationalStudent extends Student {
        private String nationality;
        private String nativeLanguage;

        public String getNationality() {
            return nationality;
        }


        public String getNativeLanguage() {
            return nativeLanguage;
        }


        public void setNationality(String nationality) {
            this.nationality = nationality;
        }


        public void setNativeLanguage(String nativeLanguage) {
            this.nativeLanguage = nativeLanguage;
        }
    }


    class LocalStudent extends Student {}

    class Course {

        int courseNum;
        String courseName, courseID;
        String instructor;
        int[] student;
        List<Integer> students = new ArrayList<>();

        public Course(int courseNum, String courseName) {

            this.courseNum = courseNum;
            this.courseName = courseName;
            this.student = new int[0];
        }

        public int getCourseNum() {
            return courseNum;
        }

        public String getCourseID() {
            return courseID;
        }

        public String getCourseName() {
            return courseName;
        }

        public String getInstructor() {
            return instructor;
        }

        public void setInstructor(String instructor) {
            this.instructor = instructor;
        }

        public void setCourseNum(int courseNum) {
            this.courseNum = courseNum;
        }

        public void setCourseID(String courseID) {
            this.courseID = courseID;
        }

        public void setCourseName(String courseName) {
            this.courseName = courseName;
        }

        public void addStudent(int studentID) {

            students.add(studentID);
        }

        public void removeStudent(int ID) {

            int index = -1;

            for (int i = 0; i < student.length; i++) {

                if (student[i] == ID) {

                    index = i;
                    break;
                }
            }

            if (index != -1) {

                int[] newStudents = new int[student.length - 1];

                System.arraycopy(students, 0, newStudents, 0, index);
                System.arraycopy(students, index + 1, newStudents, index, student.length - index - 1);

                this.student = newStudents;
            }
        }

        public void printStudents() {
            if (student.length == 0) {
                System.out.println("No students enrolled in this course.");
                return;
            }
            System.out.println("Enrolled students:");
            for (int studentID : students) {
                System.out.println("Student ID: " + studentID);
            }
        }

        public void printCourseDetails() {

            System.out.println("===============================");
            System.out.println();
            System.out.print("Course ID: " + courseID);
            System.out.print(" || Course Name: " + getCourseName());
            System.out.println(" || Instructor: " + instructor);
            System.out.println("Students: ");
            for (int studentID : students) {
                System.out.println("  - Student ID: " + studentID);
            }
            System.out.println();
        }
    }

    class LectureCourse extends Course {
        public LectureCourse(int courseNum, String courseName) {
            super(courseNum, courseName);
        }
    }

    class LabCourse extends Course {
        private int labNumber;
        private String lecturerName;

        public LabCourse(int courseNum, String courseName) {
            super(courseNum, courseName);
        }

        public int getLabNumber() {
            return labNumber;
        }

        public void setLabNumber(int labNumber) {
            this.labNumber = labNumber;
        }

        public String getLecturerName() {
            return lecturerName;
        }

        public void setLecturerName(String lecturerName) {
            this.lecturerName = lecturerName;
        }

        public void printCourseDetails() {

            System.out.println("Course ID: " + courseID);
            System.out.println("Course Name: " + getCourseName());

            System.out.println("Instructor: " + instructor);
            System.out.println("Students: ");
            for (int studentID : students) {
                System.out.println("  - Student ID: " + studentID);
            }
        }

    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        FinalProject project = new FinalProject();
        LocalStudent localStudent = project.new LocalStudent();
        InternationalStudent intStudent = project.new InternationalStudent();
        int studentType, numberOfStudents;
        List<Student> students = new ArrayList<>();
        List<Course> courses = new ArrayList<>();

        System.out.println("Enter the number of students: ");
        numberOfStudents = input.nextInt();
        input.nextLine();

        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("If you are an international student, please input 1. If you are a local student, please input 2: ");
            studentType = input.nextInt();
            input.nextLine();

            Student student;
            if (studentType == 1) {
                student = project.new InternationalStudent();
            } else if (studentType == 2) {
                student = project.new LocalStudent();
            } else {
                return;
            }

            System.out.println("Enter ID: ");
            student.setID(input.nextInt());
            input.nextLine();

            System.out.println("Enter Name: ");
            student.setName(input.nextLine());

            System.out.println("Enter Email: ");
            student.setMail(input.nextLine());

            System.out.println("Enter Course Names (comma separated): ");
            student.setCourses(input.nextLine().split(","));

            System.out.println("Enter Instructors for each course (comma separated): ");
            String[] instructors = input.nextLine().split(",");
            for (int j = 0; j < instructors.length; j++) {
                int finalJ = j;

                Course course = courses.stream()
                        .filter(c -> c.getCourseName().equals(student.getCourses()[finalJ]))
                        .findFirst()
                        .orElse(null);

                if (course != null) {
                    course.setInstructor(instructors[j]);
                } else {
                    course = project.new Course(courses.size() + 1, student.getCourses()[finalJ]);
                    course.setInstructor(instructors[j]);
                    courses.add(course);
                }


            }

            System.out.println("Enter Courses ID (comma separated): ");
            String[] courseIDs = input.nextLine().split(",");
            for (int j = 0; j < courseIDs.length; j++) {
                int finalJ = j;

                Course course = courses.stream()
                        .filter(c -> c.getCourseName().equals(student.getCourses()[finalJ]))
                        .findFirst()
                        .orElse(null);

                if (course != null) {
                    course.setCourseID(courseIDs[j]);
                } else {
                    course = project.new Course(courses.size() + 1, student.getCourses()[finalJ]);
                    course.setCourseID(courseIDs[j]);
                    courses.add(course);
                }


            }

            System.out.println("Enter Degrees (comma separated): ");
            String[] degreesStr = input.nextLine().split(",");
            double[] degrees = new double[degreesStr.length];
            for (int j = 0; j < degreesStr.length; j++) {
                degrees[j] = Double.parseDouble(degreesStr[j]);
            }
            student.setDegrees(degrees);
            student.calculateGPA();

            students.add(student);

            for (String courseName : student.getCourses()) {
                Course course = courses.stream()
                        .filter(c -> c.getCourseName().equals(courseName))
                        .findFirst()
                        .orElse(null);
                if (course == null) {
                    course = project.new Course(courses.size() + 1, courseName);
                    courses.add(course);
                }
                course.addStudent(student.getID());
            }
        }

        while (true) {
            for (Student student : students) {
                student.printStudentDetails();
            }

            for (Course course : courses) {
                course.printCourseDetails();
            }

            System.out.println("Would you like to add or remove students? (1 to add, 2 to remove, 0 or above 2 to exit): ");
            int choice = input.nextInt();
            input.nextLine();

            if (choice == 0 || choice > 2) {
                break;
            }

        }
    }
}