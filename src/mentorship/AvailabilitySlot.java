package mentorship;

import java.time.LocalDate;
import java.time.LocalTime;

public class AvailabilitySlot {
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private String status; // "Available", "Booked"
    
    public AvailabilitySlot(LocalDate date, LocalTime startTime, LocalTime endTime) {
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = "Available";
    }
    public boolean checkOverlap(AvailabilitySlot other) {
        if(!date.equals(other.getDate())){
            return false;
        }
        return startTime.isBefore(other.getEndTime())
                && endTime.isAfter(other.getStartTime());
    }

    public void markSlotBooked() {
        if(status.equals("Booked")){
            throw new IllegalStateException("Slot is already booked.");
        }
        
        status = "Booked";
    }

    public void releaseSlot() {
        status = "Available";
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
    
}
