package mentorship;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Session {
    private String status; // (Scheduled, Cancelled, Completed)
    private String studentAttendance;
    private String mentorAttendance;
    
    private MentorshipPair pair;    
    private AvailabilitySlot slot;  
    private List<Strike> strikes;   
    
    public Session(MentorshipPair pair, AvailabilitySlot slot) {
        this.pair = pair;
        this.slot = slot;
        this.status = "Scheduled";
        this.strikes = new ArrayList<>();
    }
    public void recordAttendance(String studentAttendance, String mentorAttendance) {
        if (!"Scheduled".equals(status)) {
            throw new IllegalStateException("Attendance can only be recorded for a scheduled session");
        }
        boolean studentValid = "Attended".equals(studentAttendance) || "Missed".equals(studentAttendance);
        boolean mentorValid = "Attended".equals(mentorAttendance) || "Missed".equals(mentorAttendance);
        if (!studentValid || !mentorValid) {
            throw new IllegalArgumentException("Attendance must be \"Attended\" or \"Missed\"");
        }

        this.studentAttendance = studentAttendance;
        this.mentorAttendance = mentorAttendance;

        issueStrikeIfMissed(pair.getStudent(), studentAttendance);
        issueStrikeIfMissed(pair.getMentor(), mentorAttendance);

        this.status = "Completed";

    }
    private void issueStrikeIfMissed(User user, String attendance) {
        if ("Missed".equals(attendance)) {
            Strike strike = new Strike(user, LocalDateTime.now());
            strikes.add(strike);
            user.receiveStrike(strike); // adds the strike and blocks the account at 3
        }
    }
    public boolean canChange(LocalDateTime now) {
        //Cannot modify unscheduled session or session without date
        if (this.slot == null || !"Scheduled".equalsIgnoreCase(this.status)){
            return false;
        }
        //Merge date and start time of the session
        LocalDateTime sessionStart =LocalDateTime.of(this.slot.getDate(), this.slot.getStartTime());
        //calculate cutoff time
        LocalDateTime cutoffTime = sessionStart.minusHours(12);
        //Allowing change only if the current time is before cutoff
        return now.isBefore(cutoffTime);
    }

    public void updateSession(AvailabilitySlot newSlot, LocalDateTime now) {
        // Check if the session is scheduled and change is made more than 12 hours before the start time 
        if(!canChange(now)){
            if(this.slot != null && "Scheduled".equalsIgnoreCase(this.status)){
                LocalDateTime cutoffTime = LocalDateTime.of(this.slot.getDate(), this.slot.getStartTime()).minusHours(12);
                System.out.println("Reschedule denied: Must be more than 12 hours before start time. "
                        + "Cutoff was: " + cutoffTime);
            }
            else{
                System.out.println("Reschedule denied: Session is not scheduled, please book a new session.");
            }
             return;
        }
        
        // Check the availability of the new time slot
        if(newSlot == null){
            System.out.println("Reschedule denied: No time slot was selected.");
            return;
        }
        
        if(!"Available".equalsIgnoreCase(newSlot.getStatus())){
            System.out.println("Reschedule denied: This time slot is already booked.");
            return;
        }
        
        // Book the new slot, release the old slot, and update the session
        newSlot.markSlotBooked();
        this.slot.releaseSlot();
        this.slot = newSlot;
        
        // Print confirmation and notify both participants
        System.out.println("Session rescheduled successfully to " + newSlot.getDate() + 
                " at " + newSlot.getStartTime() + ".");
        if (this.pair != null)
            System.out.println("Notification sent to both " + pair.getStudent().getName() +
                    " and " + pair.getMentor().getName() + ".");
    }
    
    public void cancelSession(LocalDateTime now) {
        
        // Check if the session can be cancelled (more than 12 hours before start)
        if(!canChange(now)){
            if(this.slot != null && "Scheduled".equalsIgnoreCase(this.status)){
                LocalDateTime cutoffTime = LocalDateTime.of(this.slot.getDate(), this.slot.getStartTime()).minusHours(12);
                System.out.println("Cancellation denied: Must be more than 12 hours before start time. "
                        + "Cutoff was: " + cutoffTime);
            }
            else if ("Cancelled".equalsIgnoreCase(this.status))
                System.out.println("Cancellation denied: Session is already cancelled.");
            else
                System.out.println("Cancellation denied: Only scheduled sessions can be cancelled.");
             return;
        }
        
        // Update session status and release the time slot
        this.status = "Cancelled";
        this.slot.releaseSlot();
        
        // Print confirmation and notify both participants
        System.out.println("Session has been cancelled and the time slot is now available.");
        if (this.pair != null)
            System.out.println("Notification sent to both " + pair.getStudent().getName() +
                    " and " + pair.getMentor().getName() + ".");
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStudentAttendance() {
        return studentAttendance;
    }

    public void setStudentAttendance(String studentAttendance) {
        this.studentAttendance = studentAttendance;
    }

    public String getMentorAttendance() {
        return mentorAttendance;
    }

    public void setMentorAttendance(String mentorAttendance) {
        this.mentorAttendance = mentorAttendance;
    }

    public AvailabilitySlot getSlot() {
        return slot;
    }

    public void setSlot(AvailabilitySlot slot) {
        this.slot = slot;
    }

    public MentorshipPair getPair() {
        return pair;
    }

    public List<Strike> getStrikes() {
        return strikes;
    }
    
    
}

