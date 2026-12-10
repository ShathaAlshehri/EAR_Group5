package mentorship;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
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
    
    public AvailabilitySlot addAvailability(LocalDate date, LocalTime startTime, LocalTime endTime) {
        if(date == null || startTime == null || endTime == null){
            throw new IllegalArgumentException("Date and time are required.");
        }
        
        if(!endTime.isAfter(startTime)){
            throw new IllegalArgumentException("End time must be after start time.");
        }
        
        if(!LocalDateTime.of(date, startTime).isAfter(LocalDateTime.now())){
            throw new IllegalArgumentException("Please select a future date and time.");
        }
        
        AvailabilitySlot newSlot = new AvailabilitySlot(date, startTime, endTime);
        
        for(AvailabilitySlot slot : availabilitySlots){
            if(newSlot.checkOverlap(slot)){
               throw new IllegalArgumentException("The slot overlaps an existing slot."); 
            }
        }
        
        availabilitySlots.add(newSlot);
        
        return newSlot;
    }
    
    public boolean removeSlot(AvailabilitySlot slot){
        if(!availabilitySlots.contains(slot)){
            return false;
        }
        
        if(slot.getStatus().equals("Booked")){
            return false;
        }
        
        return availabilitySlots.remove(slot);
    }
    
    public List<AvailabilitySlot> getAvailableSlots(){
        
        List<AvailabilitySlot> availableSlots = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        
        for(AvailabilitySlot slot : availabilitySlots){
            if(slot.getStatus().equals("Available")
                    && LocalDateTime.of(slot.getDate(), slot.getStartTime()).isAfter(now)){
                availableSlots.add(slot);
            }
        }
        
        return availableSlots;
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
        return new ArrayList<>(availabilitySlots);
    }
    
    

    
    }
    

