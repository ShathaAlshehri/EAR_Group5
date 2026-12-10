package mentorship;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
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
    
    public List<AvailabilitySlot> viewAvailableSlots(){
        if(!"Active".equalsIgnoreCase(getAccountStatus())){
            throw new IllegalStateException("Your account is blocked");
        }
        if(mentorshipPair == null || mentorshipPair.getMentor() == null){
            throw new IllegalStateException("You do not have an assigned mentor yet");
        }
        List<AvailabilitySlot> availableSlots = new ArrayList<>();
        for (AvailabilitySlot slot : mentorshipPair.getMentor().getAvailabilitySlots()){
            boolean isAvailable = "Available".equalsIgnoreCase(slot.getStatus());
            boolean isFuture = LocalDateTime.of(slot.getDate(), slot.getStartTime()).isAfter(LocalDateTime.now());
            if (isAvailable && isFuture){
                availableSlots.add(slot);
            } 
        }
        if(availableSlots.isEmpty()){
            throw new IllegalStateException("Your mentor has no open slots right now");
        }
        return availableSlots;
    }
    
    public Session bookSession(AvailabilitySlot slot) {
        if(!"Active".equalsIgnoreCase(getAccountStatus())){
            throw new IllegalStateException("Your account is blocked");
        }
        if(mentorshipPair == null || mentorshipPair.getMentor() == null){
            throw new IllegalStateException("You do not have an assigned mentor yet");
        }
        LocalDateTime slotStart = LocalDateTime.of(slot.getDate(),slot.getStartTime());
        if(!slotStart.isAfter(LocalDateTime.now())){
            throw new IllegalArgumentException("You can not book a slot in the past");
        }
        if(!"Available".equalsIgnoreCase(slot.getStatus())){
            throw new IllegalStateException("This slot was just taken, please pick another one");
        }
        
        slot.markBooked();
        Session session = new Session(mentorshipPair, slot);
        mentorshipPair.getSessions().add(session);
        
        System.out.println("Notification: " + mentorshipPair.getMentor().getName() +" new session booked on " + slot.getDate() + " at " + slot.getStartTime());
        
        return session;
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
