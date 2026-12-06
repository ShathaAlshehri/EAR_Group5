package mentorship;

public class Student extends User {
    private String academicDetails;
    private String grades;
    private String goals;
    
    private MentorshipPair mentorshipPair;

    public Student(int userID, String name, String academicDetails, String grades, String goals) {
        super(userID, name);
        this.academicDetails = academicDetails;
        this.grades = grades;
        this.goals = goals;
    }
    
    public Session bookSession(AvailabilitySlot slot) {
        throw new UnsupportedOperationException("TODO");
    }

    public void viewDashboard() {
        throw new UnsupportedOperationException("TODO");
    }

    public String getAcademicDetails() {
        return academicDetails;
    }

    public void setAcademicDetails(String academicDetails) {
        this.academicDetails = academicDetails;
    }

    public String getGrades() {
        return grades;
    }

    public void setGrades(String grades) {
        this.grades = grades;
    }

    public String getGoals() {
        return goals;
    }

    public void setGoals(String goals) {
        this.goals = goals;
    }

    public MentorshipPair getMentorshipPair() {
        return mentorshipPair;
    }

    public void setMentorshipPair(MentorshipPair mentorshipPair) {
        this.mentorshipPair = mentorshipPair;
    }
    
    
}
