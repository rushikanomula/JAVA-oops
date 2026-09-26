import java.util.ArrayList;

class Student {
    private final int studentId;
    private String name;
    private String mobileNumber;

    private ArrayList<Course> enrolledCourses;
    private ArrayList<Course> previousCourses;
    private ArrayList<Certificate> certificates;
    private ArrayList<Payment> payments;

    Student(int studentId, String name, String mobileNumber) {
        this.studentId = studentId;
        this.name = name;
        this.mobileNumber = mobileNumber;

        enrolledCourses = new ArrayList<Course>();
        previousCourses = new ArrayList<Course>();
        certificates = new ArrayList<Certificate>();
        payments = new ArrayList<Payment>();
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public boolean enrollCourse(Course course) {
        if (course == null || isEnrolled(course.getCourseId())) {
            return false;
        }

        enrolledCourses.add(course);
        System.out.println(name + " enrolled in "
                + course.getCourseName());

        return true;
    }

    public boolean withdrawCourse(int courseId) {
        Course course = findCourse(courseId);

        if (course == null) {
            return false;
        }

        enrolledCourses.remove(course);

        if (!previousCourses.contains(course)) {
            previousCourses.add(course);
        }

        System.out.println(name + " withdrew from "
                + course.getCourseName());

        return true;
    }

    public boolean isEnrolled(int courseId) {
        return findCourse(courseId) != null;
    }

    public Course findCourse(int courseId) {
        for (Course course : enrolledCourses) {
            if (course.getCourseId() == courseId) {
                return course;
            }
        }

        return null;
    }

    public boolean addPreviousCourse(Course course) {
        if (course == null || previousCourses.contains(course)) {
            return false;
        }

        previousCourses.add(course);
        return true;
    }

    public ArrayList<Course> getPreviousCourses() {
        return new ArrayList<Course>(previousCourses);
    }

    public ArrayList<Course> getEnrolledCourses() {
        return new ArrayList<Course>(enrolledCourses);
    }

    public boolean openCourse(int courseId) {
        Course course = findCourse(courseId);

        if (course == null) {
            return false;
        }

        course.openCourse();
        return true;
    }

    public double viewProgress(int courseId) {
        Course course = findCourse(courseId);

        if (course == null) {
            return 0;
        }

        return course.calculateProgress();
    }

    public boolean addCertificate(Certificate certificate) {
        if (certificate == null) {
            return false;
        }

        certificates.add(certificate);
        return true;
    }

    public Certificate findCertificate(String certificateId) {
        for (Certificate certificate : certificates) {
            if (certificate.getCertificateId()
                    .equals(certificateId)) {
                return certificate;
            }
        }

        return null;
    }

    public boolean addPayment(Payment payment) {
        if (payment == null) {
            return false;
        }

        payments.add(payment);
        return true;
    }

    public ArrayList<Payment> getPayments() {
        return new ArrayList<Payment>(payments);
    }

    public void displayStudentDetails() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Mobile     : " + mobileNumber);
    }

    public void displayEnrolledCourses() {
        System.out.println("\n--- Current Enrolled Courses ---");

        if (enrolledCourses.isEmpty()) {
            System.out.println("No current courses.");
            return;
        }

        for (Course course : enrolledCourses) {
            System.out.println(
                    course.getCourseId()
                    + " - "
                    + course.getCourseName()
            );
        }
    }

    public void displayPreviousCourses() {
        System.out.println("\n--- Previous Courses ---");

        if (previousCourses.isEmpty()) {
            System.out.println("No previous courses.");
            return;
        }

        for (Course course : previousCourses) {
            System.out.println(
                    course.getCourseId()
                    + " - "
                    + course.getCourseName()
            );
        }
    }

    public void displayCertificates() {
        System.out.println("\n--- Previous Certificates ---");

        if (certificates.isEmpty()) {
            System.out.println("No certificates available.");
            return;
        }

        for (Certificate certificate : certificates) {
            certificate.displayCertificateDetails();
        }
    }

    public void displayPaymentHistory() {
        System.out.println("\n--- Payment History ---");

        if (payments.isEmpty()) {
            System.out.println("No payments available.");
            return;
        }

        for (Payment payment : payments) {
            payment.displayPaymentDetails();
        }
    }

    public int getTotalCourses() {
        return enrolledCourses.size();
    }

    public int getPreviousCourseCount() {
        return previousCourses.size();
    }

    public int getCertificateCount() {
        return certificates.size();
    }

    public int getPaymentCount() {
        return payments.size();
    }
}


class Course {
    private final int courseId;
    private String courseName;
    private String instructor;

    private ArrayList<LearningContent> contents;

    Course(int courseId, String courseName, String instructor) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;

        contents = new ArrayList<LearningContent>();
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public boolean addContent(LearningContent content) {
        if (content == null ||
                findContent(content.getContentId()) != null) {
            return false;
        }

        contents.add(content);
        return true;
    }

    public boolean removeContent(int contentId) {
        LearningContent content = findContent(contentId);

        if (content == null) {
            return false;
        }

        contents.remove(content);
        return true;
    }

    public LearningContent findContent(int contentId) {
        for (LearningContent content : contents) {
            if (content.getContentId() == contentId) {
                return content;
            }
        }

        return null;
    }

    public ArrayList<LearningContent> getContents() {
        return new ArrayList<LearningContent>(contents);
    }

    public int getContentCount() {
        return contents.size();
    }

    public int getCompletedContentCount() {
        int count = 0;

        for (LearningContent content : contents) {
            if (content.isCompleted()) {
                count++;
            }
        }

        return count;
    }

    public double calculateProgress() {
        if (contents.isEmpty()) {
            return 0;
        }

        return ((double) getCompletedContentCount()
                / contents.size()) * 100;
    }

    public int calculateTotalDuration() {
        int total = 0;

        for (LearningContent content : contents) {
            total += content.getDuration();
        }

        return total;
    }

    public boolean isCourseCompleted() {
        if (contents.isEmpty()) {
            return false;
        }

        for (LearningContent content : contents) {
            if (!content.isCompleted()) {
                return false;
            }
        }

        return true;
    }

    public void openCourse() {
        System.out.println("\nOpening Course: "
                + courseName);

        System.out.println("Instructor: "
                + instructor);
    }

    public void displayContent() {
        System.out.println(
                "\n--- " + courseName
                + " Learning Content ---"
        );

        if (contents.isEmpty()) {
            System.out.println("No learning content.");
            return;
        }

        for (LearningContent content : contents) {
            content.displayContentDetails();
        }
    }

    public void displayCourseProgress() {
        System.out.println("\n--- Course Progress ---");

        System.out.println("Course: "
                + courseName);

        System.out.println(
                "Completed Items: "
                + getCompletedContentCount()
                + "/"
                + contents.size()
        );

        System.out.println(
                "Progress: "
                + String.format(
                        "%.2f",
                        calculateProgress()
                )
                + "%"
        );
    }

    public void displayCourseDetails() {
        System.out.println("\n--- Course Details ---");

        System.out.println("Course ID: "
                + courseId);

        System.out.println("Course Name: "
                + courseName);

        System.out.println("Instructor: "
                + instructor);

        System.out.println("Content Count: "
                + contents.size());

        System.out.println(
                "Total Duration: "
                + calculateTotalDuration()
                + " minutes"
        );
    }
}


abstract class LearningContent {
    private final int contentId;
    private String title;
    private int duration;
    private boolean completed;

    LearningContent(int contentId,
                    String title,
                    int duration) {

        this.contentId = contentId;
        this.title = title;
        this.duration = duration;
        this.completed = false;
    }

    public int getContentId() {
        return contentId;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDuration(int duration) {
        if (duration >= 0) {
            this.duration = duration;
        }
    }

    public final void markCompleted() {
        completed = true;

        System.out.println(
                title
                + " marked as Completed."
        );
    }

    public boolean checkCompletion() {
        return completed;
    }

    public void openContent() {
        System.out.println(
                "Opening: "
                + title
        );
    }

    public void displayContentDetails() {
        System.out.println(
                "ID: "
                + contentId
                + " | Title: "
                + title
                + " | Duration: "
                + duration
                + " mins"
                + " | Status: "
                + (completed
                ? "Completed"
                : "Not Completed")
        );
    }
}


class VideoLesson extends LearningContent {
    private int minutesWatched;
    private boolean playing;

    VideoLesson(int contentId,
                String title,
                int duration) {

        super(contentId, title, duration);

        minutesWatched = 0;
        playing = false;
    }

    public int getMinutesWatched() {
        return minutesWatched;
    }

    public boolean isPlaying() {
        return playing;
    }

    public void playVideo() {
        playing = true;

        System.out.println(
                "Playing video: "
                + getTitle()
        );
    }

    public void pauseVideo() {
        playing = false;

        System.out.println(
                "Video paused at "
                + minutesWatched
                + " minutes."
        );
    }

    public void updateWatchProgress(int minutes) {
        if (minutes < 0) {
            System.out.println(
                    "Invalid watch time."
            );
            return;
        }

        minutesWatched += minutes;

        if (minutesWatched > getDuration()) {
            minutesWatched = getDuration();
        }

        System.out.println(
                "Video progress saved: "
                + minutesWatched
                + "/"
                + getDuration()
                + " minutes"
        );

        if (minutesWatched == getDuration()) {
            markCompleted();
            playing = false;
        }
    }

    public void resumeWatching() {
        playing = true;

        System.out.println(
                "Resuming "
                + getTitle()
                + " from "
                + minutesWatched
                + " minutes."
        );
    }

    @Override
    public void openContent() {
        System.out.println(
                "Opening Video Lesson: "
                + getTitle()
        );

        System.out.println(
                "Saved Position: "
                + minutesWatched
                + " minutes"
        );
    }

    @Override
    public void displayContentDetails() {
        System.out.println(
                "ID: "
                + getContentId()
                + " | Type: Video Lesson"
                + " | Title: "
                + getTitle()
                + " | Duration: "
                + getDuration()
                + " mins"
                + " | Watched: "
                + minutesWatched
                + " mins"
                + " | Status: "
                + (isCompleted()
                ? "Completed"
                : "Not Completed")
        );
    }
}


class ReadingMaterial extends LearningContent {
    private int totalPages;
    private int currentPage;

    ReadingMaterial(int contentId,
                    String title,
                    int totalPages,
                    int duration) {

        super(contentId, title, duration);

        this.totalPages = totalPages;
        currentPage = 0;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void openMaterial() {
        System.out.println(
                "Opening Reading Material: "
                + getTitle()
        );

        System.out.println(
                "Continue from page "
                + currentPage
                + " of "
                + totalPages
        );
    }

    public void updateCurrentPage(int pageNumber) {
        if (pageNumber < 0 ||
                pageNumber > totalPages) {

            System.out.println(
                    "Invalid page number."
            );

            return;
        }

        currentPage = pageNumber;

        System.out.println(
                "Current page saved: "
                + currentPage
        );

        if (currentPage == totalPages) {
            markCompleted();
        }
    }

    public void continueReading() {
        System.out.println(
                "Continuing "
                + getTitle()
                + " from page "
                + currentPage
        );
    }

    @Override
    public void openContent() {
        openMaterial();
    }

    @Override
    public void displayContentDetails() {
        System.out.println(
                "ID: "
                + getContentId()
                + " | Type: Reading Material"
                + " | Title: "
                + getTitle()
                + " | Pages: "
                + totalPages
                + " | Current Page: "
                + currentPage
                + " | Status: "
                + (isCompleted()
                ? "Completed"
                : "Not Completed")
        );
    }
}


class Question {
    private final int questionNumber;
    private String questionText;
    private String correctAnswer;

    Question(int questionNumber,
             String questionText,
             String correctAnswer) {

        this.questionNumber = questionNumber;
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }

    public int getQuestionNumber() {
        return questionNumber;
    }

    public String getQuestionText() {
        return questionText;
    }

    public boolean checkAnswer(String answer) {
        if (answer == null) {
            return false;
        }

        return correctAnswer.equalsIgnoreCase(
                answer.trim()
        );
    }

    public void displayQuestion() {
        System.out.println(
                questionNumber
                + ". "
                + questionText
        );
    }
}


class Quiz extends LearningContent {
    private ArrayList<Question> questions;
    private ArrayList<String> submittedAnswers;

    private int correctAnswers;
    private boolean quizStarted;
    private boolean quizSubmitted;
    private double passPercentage;

    Quiz(int contentId,
         String title,
         int duration,
         double passPercentage) {

        super(contentId, title, duration);

        questions = new ArrayList<Question>();
        submittedAnswers = new ArrayList<String>();

        correctAnswers = 0;
        quizStarted = false;
        quizSubmitted = false;

        this.passPercentage = passPercentage;
    }

    public boolean addQuestion(Question question) {
        if (question == null) {
            return false;
        }

        for (Question q : questions) {
            if (q.getQuestionNumber()
                    == question.getQuestionNumber()) {

                return false;
            }
        }

        questions.add(question);
        submittedAnswers.add(null);

        return true;
    }

    public Question findQuestion(int questionNumber) {
        for (Question question : questions) {
            if (question.getQuestionNumber()
                    == questionNumber) {

                return question;
            }
        }

        return null;
    }

    private int findQuestionIndex(int questionNumber) {
        for (int i = 0; i < questions.size(); i++) {

            if (questions.get(i)
                    .getQuestionNumber()
                    == questionNumber) {

                return i;
            }
        }

        return -1;
    }

    public void startQuiz() {
        quizStarted = true;
        quizSubmitted = false;
        correctAnswers = 0;

        System.out.println(
                "\nStarting Quiz: "
                + getTitle()
        );

        System.out.println(
                "Total Questions: "
                + questions.size()
        );

        for (Question question : questions) {
            question.displayQuestion();
        }
    }

    public boolean submitAnswer(int questionNumber,
                                String answer) {

        if (!quizStarted ||
                quizSubmitted ||
                answer == null) {

            return false;
        }

        int index =
                findQuestionIndex(questionNumber);

        if (index == -1) {
            return false;
        }

        submittedAnswers.set(index, answer);

        System.out.println(
                "Answer submitted for Question "
                + questionNumber
        );

        return true;
    }

    public boolean allQuestionsAnswered() {
        if (questions.isEmpty()) {
            return false;
        }

        for (String answer : submittedAnswers) {
            if (answer == null) {
                return false;
            }
        }

        return true;
    }

    public double calculateScore() {
        if (!allQuestionsAnswered()) {
            return 0;
        }

        correctAnswers = 0;

        for (int i = 0; i < questions.size(); i++) {

            if (questions.get(i)
                    .checkAnswer(
                            submittedAnswers.get(i))) {

                correctAnswers++;
            }
        }

        quizSubmitted = true;

        double score =
                ((double) correctAnswers
                / questions.size()) * 100;

        if (score >= passPercentage) {
            markCompleted();
        }

        return score;
    }

    public boolean hasPassed() {
        if (!quizSubmitted) {
            return false;
        }

        double score =
                ((double) correctAnswers
                / questions.size()) * 100;

        return score >= passPercentage;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getQuestionCount() {
        return questions.size();
    }

    public double getPassPercentage() {
        return passPercentage;
    }

    @Override
    public void openContent() {
        System.out.println(
                "Opening Quiz: "
                + getTitle()
        );
    }

    @Override
    public void displayContentDetails() {
        System.out.println(
                "ID: "
                + getContentId()
                + " | Type: Quiz"
                + " | Title: "
                + getTitle()
                + " | Questions: "
                + questions.size()
                + " | Pass: "
                + passPercentage
                + "%"
                + " | Status: "
                + (isCompleted()
                ? "Completed"
                : "Not Completed")
        );
    }
}


class Payment {
    private final int paymentId;
    private double amount;
    private String paymentMode;
    private String paymentStatus;
    private Course course;

    Payment(int paymentId,
            double amount,
            String paymentMode,
            Course course) {

        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentMode = paymentMode;
        this.paymentStatus = "Pending";
        this.course = course;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public Course getCourse() {
        return course;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public boolean makePayment(double amount) {
        if (amount != this.amount) {
            System.out.println(
                    "Incorrect payment amount."
            );

            return false;
        }

        if (paymentStatus.equals("Paid")) {
            System.out.println(
                    "Payment already completed."
            );

            return false;
        }

        paymentStatus = "Paid";

        System.out.println(
                "Payment successful."
        );

        return true;
    }

    public boolean isPaid() {
        return paymentStatus.equals("Paid");
    }

    public boolean isPending() {
        return paymentStatus.equals("Pending");
    }

    public void displayPaymentDetails() {
        System.out.println(
                "Payment ID: "
                + paymentId
                + " | Course: "
                + course.getCourseName()
                + " | Amount: ₹"
                + amount
                + " | Mode: "
                + paymentMode
                + " | Status: "
                + paymentStatus
        );
    }
}


class Certificate {
    private final String certificateId;
    private String studentName;
    private String courseName;
    private String completionDate;

    Certificate(String certificateId,
                String studentName,
                String courseName,
                String completionDate) {

        this.certificateId = certificateId;
        this.studentName = studentName;
        this.courseName = courseName;
        this.completionDate = completionDate;
    }

    public String getCertificateId() {
        return certificateId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCompletionDate() {
        return completionDate;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCompletionDate(String completionDate) {
        this.completionDate = completionDate;
    }

    public void displayCertificateDetails() {
        System.out.println("\n==============================");
        System.out.println("          CERTIFICATE");
        System.out.println("==============================");

        System.out.println(
                "Certificate ID : "
                + certificateId
        );

        System.out.println(
                "Student Name   : "
                + studentName
        );

        System.out.println(
                "Course Name    : "
                + courseName
        );

        System.out.println(
                "Completion Date: "
                + completionDate
        );

        System.out.println("==============================");
    }
}


final class PlatformConfiguration {
    private String platformName;
    private String supportEmail;
    private int maximumLoginAttempts;
    private double defaultQuizPassPercentage;

    PlatformConfiguration(
            String platformName,
            String supportEmail,
            int maximumLoginAttempts,
            double defaultQuizPassPercentage) {

        this.platformName = platformName;
        this.supportEmail = supportEmail;
        this.maximumLoginAttempts =
                maximumLoginAttempts;

        this.defaultQuizPassPercentage =
                defaultQuizPassPercentage;
    }

    public String getPlatformName() {
        return platformName;
    }

    public String getSupportEmail() {
        return supportEmail;
    }

    public int getMaximumLoginAttempts() {
        return maximumLoginAttempts;
    }

    public double getDefaultQuizPassPercentage() {
        return defaultQuizPassPercentage;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
    }

    public void setSupportEmail(String supportEmail) {
        this.supportEmail = supportEmail;
    }

    public void setMaximumLoginAttempts(
            int maximumLoginAttempts) {

        this.maximumLoginAttempts =
                maximumLoginAttempts;
    }

    public void setDefaultQuizPassPercentage(
            double percentage) {

        this.defaultQuizPassPercentage =
                percentage;
    }

    public boolean validateConfiguration() {
        return platformName != null
                && !platformName.isEmpty()
                && supportEmail != null
                && !supportEmail.isEmpty()
                && maximumLoginAttempts > 0
                && defaultQuizPassPercentage >= 0
                && defaultQuizPassPercentage <= 100;
    }

    public void displayConfiguration() {
        System.out.println(
                "\n--- Platform Configuration ---"
        );

        System.out.println(
                "Platform Name: "
                + platformName
        );

        System.out.println(
                "Support Email: "
                + supportEmail
        );

        System.out.println(
                "Maximum Login Attempts: "
                + maximumLoginAttempts
        );

        System.out.println(
                "Default Quiz Pass Percentage: "
                + defaultQuizPassPercentage
                + "%"
        );
    }
}


class LearnSphereSystem {
    private ArrayList<Course> courses;
    private ArrayList<Student> students;

    private int nextCertificateNumber;

    LearnSphereSystem() {
        courses = new ArrayList<Course>();
        students = new ArrayList<Student>();

        nextCertificateNumber = 1001;
    }

    public boolean registerCourse(Course course) {
        if (course == null ||
                findCourse(course.getCourseId()) != null) {

            return false;
        }

        courses.add(course);
        return true;
    }

    public Course findCourse(int courseId) {
        for (Course course : courses) {
            if (course.getCourseId() == courseId) {
                return course;
            }
        }

        return null;
    }

    public boolean registerStudent(Student student) {
        if (student == null ||
                findStudent(student.getStudentId()) != null) {

            return false;
        }

        students.add(student);
        return true;
    }

    public Student findStudent(int studentId) {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                return student;
            }
        }

        return null;
    }

    public Certificate generateCertificate(
            Student student,
            Course course,
            String completionDate) {

        if (student == null ||
                course == null) {

            return null;
        }

        if (!student.isEnrolled(
                course.getCourseId())) {

            return null;
        }

        if (!course.isCourseCompleted()) {
            return null;
        }

        boolean quizPassed = false;

        for (LearningContent content :
                course.getContents()) {

            if (content instanceof Quiz) {

                Quiz quiz = (Quiz) content;

                if (quiz.hasPassed()) {
                    quizPassed = true;
                }
            }
        }

        if (!quizPassed) {
            return null;
        }

        String certificateId =
                "CERT"
                + nextCertificateNumber++;

        Certificate certificate =
                new Certificate(
                        certificateId,
                        student.getName(),
                        course.getCourseName(),
                        completionDate
                );

        student.addCertificate(certificate);

        return certificate;
    }

    public void displayAllCourses() {
        System.out.println(
                "\n--- All Courses ---"
        );

        for (Course course : courses) {
            course.displayCourseDetails();
        }
    }

    public int getCourseCount() {
        return courses.size();
    }

    public int getStudentCount() {
        return students.size();
    }
}


public class LearnSphere {
    public static void main(String[] args) {

        System.out.println(
                "========================================"
        );

        System.out.println(
                "       LEARNSPHERE ONLINE PLATFORM"
        );

        System.out.println(
                "========================================"
        );


        PlatformConfiguration configuration =
                new PlatformConfiguration(
                        "LearnSphere",
                        "support@learnsphere.com",
                        3,
                        60
                );

        configuration.displayConfiguration();

        System.out.println(
                "\nConfiguration Valid: "
                + configuration.validateConfiguration()
        );


        LearnSphereSystem system =
                new LearnSphereSystem();


        Student rahul =
                new Student(
                        501,
                        "Rahul",
                        "9876543210"
                );

        system.registerStudent(rahul);


        Course javaCourse =
                new Course(
                        101,
                        "Java Programming",
                        "Dr. Kumar"
                );

        Course pythonCourse =
                new Course(
                        102,
                        "Python Fundamentals",
                        "Dr. Priya"
                );

        Course webCourse =
                new Course(
                        103,
                        "Web Development",
                        "Dr. Anil"
                );

        system.registerCourse(javaCourse);
        system.registerCourse(pythonCourse);
        system.registerCourse(webCourse);


        VideoLesson introduction =
                new VideoLesson(
                        1001,
                        "Introduction to Java",
                        40
                );


        ReadingMaterial variables =
                new ReadingMaterial(
                        1002,
                        "Java Variables and Data Types",
                        20,
                        30
                );


        VideoLesson classesObjects =
                new VideoLesson(
                        1003,
                        "Classes and Objects",
                        50
                );


        Quiz javaQuiz =
                new Quiz(
                        1004,
                        "Java Basics Quiz",
                        20,
                        60
                );


        javaQuiz.addQuestion(
                new Question(
                        1,
                        "Which keyword is used to create a class?",
                        "class"
                )
        );

        javaQuiz.addQuestion(
                new Question(
                        2,
                        "Which keyword is used for inheritance?",
                        "extends"
                )
        );

        javaQuiz.addQuestion(
                new Question(
                        3,
                        "Which keyword creates an object?",
                        "new"
                )
        );

        javaQuiz.addQuestion(
                new Question(
                        4,
                        "Which method is the entry point of Java?",
                        "main"
                )
        );

        javaQuiz.addQuestion(
                new Question(
                        5,
                        "Which type stores true or false?",
                        "boolean"
                )
        );


        javaCourse.addContent(introduction);
        javaCourse.addContent(variables);
        javaCourse.addContent(classesObjects);
        javaCourse.addContent(javaQuiz);


        System.out.println(
                "\n--- Java Course Created ---"
        );

        javaCourse.displayCourseDetails();


        System.out.println(
                "\n--- Student Enrollment ---"
        );

        rahul.enrollCourse(javaCourse);

        rahul.enrollCourse(pythonCourse);

        System.out.println(
                "Is Rahul enrolled in Java? "
                + rahul.isEnrolled(101)
        );

        rahul.displayEnrolledCourses();


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       COURSE CONTENT"
        );

        System.out.println(
                "========================================"
        );

        javaCourse.displayContent();


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       VIDEO LESSON"
        );

        System.out.println(
                "========================================"
        );

        introduction.openContent();

        introduction.playVideo();

        introduction.updateWatchProgress(15);

        introduction.pauseVideo();

        System.out.println(
                "Saved Progress: "
                + introduction.getMinutesWatched()
                + " minutes"
        );

        System.out.println(
                "\nRahul returns later..."
        );

        introduction.resumeWatching();

        introduction.updateWatchProgress(25);

        System.out.println(
                "Video Completed: "
                + introduction.isCompleted()
        );


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       READING MATERIAL"
        );

        System.out.println(
                "========================================"
        );

        variables.openMaterial();

        variables.updateCurrentPage(8);

        System.out.println(
                "Saved Page: "
                + variables.getCurrentPage()
        );

        System.out.println(
                "\nRahul returns later..."
        );

        variables.continueReading();

        variables.updateCurrentPage(20);

        System.out.println(
                "Reading Completed: "
                + variables.isCompleted()
        );


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       QUIZ"
        );

        System.out.println(
                "========================================"
        );

        javaQuiz.openContent();

        javaQuiz.startQuiz();

        javaQuiz.submitAnswer(
                1,
                "class"
        );

        javaQuiz.submitAnswer(
                2,
                "extends"
        );

        javaQuiz.submitAnswer(
                3,
                "new"
        );

        javaQuiz.submitAnswer(
                4,
                "main"
        );

        javaQuiz.submitAnswer(
                5,
                "object"
        );


        double score =
                javaQuiz.calculateScore();


        System.out.println(
                "\nCorrect Answers: "
                + javaQuiz.getCorrectAnswers()
                + "/"
                + javaQuiz.getQuestionCount()
        );

        System.out.println(
                "Quiz Score: "
                + String.format("%.0f", score)
                + "%"
        );


        if (javaQuiz.hasPassed()) {
            System.out.println(
                    "Quiz Passed"
            );
        } else {
            System.out.println(
                    "Quiz Failed"
            );
        }


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       COURSE PROGRESS"
        );

        System.out.println(
                "========================================"
        );

        javaCourse.displayCourseProgress();


        System.out.println(
                "\nRahul's Current Progress: "
                + String.format(
                        "%.2f",
                        rahul.viewProgress(101)
                )
                + "%"
        );


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       PAYMENT"
        );

        System.out.println(
                "========================================"
        );


        Payment javaPayment =
                new Payment(
                        7001,
                        4999,
                        "UPI",
                        javaCourse
                );

        rahul.addPayment(javaPayment);

        System.out.println(
                "Payment Status Before Payment: "
                + javaPayment.getPaymentStatus()
        );

        javaPayment.makePayment(4999);

        System.out.println(
                "Payment Status After Payment: "
                + javaPayment.getPaymentStatus()
        );

        javaPayment.displayPaymentDetails();


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       CERTIFICATE"
        );

        System.out.println(
                "========================================"
        );


        Certificate certificate =
                system.generateCertificate(
                        rahul,
                        javaCourse,
                        "17-09-2026"
                );


        if (certificate != null) {

            System.out.println(
                    "Certificate generated successfully."
            );

            certificate.displayCertificateDetails();

            System.out.println(
                    "Certificate ID remains: "
                    + certificate.getCertificateId()
            );

        } else {

            System.out.println(
                    "Certificate cannot be generated."
            );
        }


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       PREVIOUS COURSES"
        );

        System.out.println(
                "========================================"
        );

        rahul.displayPreviousCourses();


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       PAYMENT HISTORY"
        );

        System.out.println(
                "========================================"
        );

        rahul.displayPaymentHistory();


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       PREVIOUS CERTIFICATES"
        );

        System.out.println(
                "========================================"
        );

        rahul.displayCertificates();


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       FINAL COURSE DETAILS"
        );

        System.out.println(
                "========================================"
        );

        javaCourse.displayCourseDetails();

        javaCourse.displayContent();

        javaCourse.displayCourseProgress();


        System.out.println(
                "\nTotal Current Courses: "
                + rahul.getTotalCourses()
        );

        System.out.println(
                "Total Previous Courses: "
                + rahul.getPreviousCourseCount()
        );

        System.out.println(
                "Total Certificates: "
                + rahul.getCertificateCount()
        );

        System.out.println(
                "Total Payments: "
                + rahul.getPaymentCount()
        );


        System.out.println(
                "\n========================================"
        );

        System.out.println(
                "       TEST SCENARIO COMPLETE"
        );

        System.out.println(
                "========================================"
        );
    }
}
