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
    public boolean overlapsWith(AvailabilitySlot other) {
        throw new UnsupportedOperationException("TODO");
    }

    public void markBooked() {
        throw new UnsupportedOperationException("TODO");
    }

    public void release() {
        throw new UnsupportedOperationException("TODO");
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
