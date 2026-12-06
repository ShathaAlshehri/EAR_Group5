package mentorship;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Mentor extends User {
    private String professionalBackground;
    private String expertiseCredentials;
    private List<MentorshipPair> mentorshipPairs;
    private List<AvailabilitySlot> availabilitySlots;
    
    public Mentor(int userID, String name, String professionalBackground, String expertiseCredentials) {
        super(userID, name);
        this.professionalBackground = professionalBackground;
        this.expertiseCredentials = expertiseCredentials;
        this.mentorshipPairs = new ArrayList<>();
        this.availabilitySlots = new ArrayList<>();
    }
    
    public AvailabilitySlot setAvailability(LocalDate date, LocalTime startTime, LocalTime endTime) {
        throw new UnsupportedOperationException("TODO");
    }

    public void updateDashboard(Student student, String notes) {
        throw new UnsupportedOperationException("TODO");
    }

    public String getProfessionalBackground() {
        return professionalBackground;
    }

    public void setProfessionalBackground(String professionalBackground) {
        this.professionalBackground = professionalBackground;
    }

    public String getExpertiseCredentials() {
        return expertiseCredentials;
    }

    public void setExpertiseCredentials(String expertiseCredentials) {
        this.expertiseCredentials = expertiseCredentials;
    }

    public List<MentorshipPair> getMentorshipPairs() {
        return mentorshipPairs;
    }

    public List<AvailabilitySlot> getAvailabilitySlots() {
        return availabilitySlots;
    }
    
    

    
    }
    

