package mentorship;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Function3Demo {

    public static void main(String[] args) {
        try (PrintWriter writer = new PrintWriter("Function3_output.txt")) {

            //Setup sample student, mentor, and pair
            Student student = new Student(1, "Sara", "CS", "4.8", "Improve Java");
            Mentor mentor = new Mentor(2, "Dr. Ahmed", "Software Engineering", "PhD");
            MentorshipPair pair = new MentorshipPair(101, student, mentor);

            //Create sample slots
            AvailabilitySlot slot1 = new AvailabilitySlot(
                    LocalDate.of(2026, 12, 20), LocalTime.of(14, 0), LocalTime.of(15, 0));
            slot1.markSlotBooked();

            AvailabilitySlot slot2 = new AvailabilitySlot(
                    LocalDate.of(2026, 12, 22), LocalTime.of(16, 0), LocalTime.of(17, 0));

            AvailabilitySlot slot3 = new AvailabilitySlot(
                    LocalDate.of(2026, 12, 23), LocalTime.of(10, 0), LocalTime.of(11, 0));
            slot3.markSlotBooked();

            Session session = new Session(pair, slot1);

            LocalDateTime moreThan12HoursBefore = LocalDateTime.of(2026, 12, 19, 14, 0);
            LocalDateTime lessThan12HoursBefore = LocalDateTime.of(2026, 12, 20, 9, 0);

            // --- 1. canChange() ---
            writer.println("=== 1. Testing canChange() ===");
            writer.println("More than 12 hours before session: " + session.canChange(moreThan12HoursBefore));
            writer.println("Less than 12 hours before session: " + session.canChange(lessThan12HoursBefore));

            // --- 2. updateSession() Denied (< 12 hours) ---
            writer.println("\n=== 2. Reschedule Denied (Less than 12 hours) ===");
            session.updateSession(slot2, lessThan12HoursBefore);
            if (session.getSlot() == slot1) {
                LocalDateTime cutoff = LocalDateTime.of(slot1.getDate(), slot1.getStartTime()).minusHours(12);
                writer.println("Reschedule denied: Must be more than 12 hours before start time. Cutoff was: " + cutoff);
            }

            // --- 3. updateSession() Denied (Already booked) ---
            writer.println("\n=== 3. Reschedule Denied (Slot already booked) ===");
            session.updateSession(slot3, moreThan12HoursBefore);
            if (session.getSlot() == slot1) {
                writer.println("Reschedule denied: This time slot is already booked.");
            }

            // --- 4. updateSession() Success ---
            writer.println("\n=== 4. Successful Reschedule ===");
            session.updateSession(slot2, moreThan12HoursBefore);
            if (session.getSlot() == slot2) {
                writer.println("Session rescheduled successfully to " + slot2.getDate() + " at " + slot2.getStartTime() + ".");
                writer.println("Notification sent to both " + pair.getStudent().getName() + " and " + pair.getMentor().getName() + ".");
            }

            // --- 5. cancelSession() Denied (< 12 hours) ---
            writer.println("\n=== 5. Cancel Denied (Less than 12 hours) ===");
            LocalDateTime closeToSlot2 = LocalDateTime.of(2026, 12, 22, 10, 0);
            session.cancelSession(closeToSlot2);
            if ("Scheduled".equalsIgnoreCase(session.getStatus())) {
                LocalDateTime cutoff2 = LocalDateTime.of(slot2.getDate(), slot2.getStartTime()).minusHours(12);
                writer.println("Cancellation denied: Must be more than 12 hours before start time. Cutoff was: " + cutoff2);
            }

            // --- 6. cancelSession() Success ---
            writer.println("\n=== 6. Successful Cancel ===");
            LocalDateTime earlyForSlot2 = LocalDateTime.of(2026, 12, 21, 10, 0);
            session.cancelSession(earlyForSlot2);
            if ("Cancelled".equalsIgnoreCase(session.getStatus())) {
                writer.println("Session has been cancelled and the time slot is now available.");
                writer.println("Notification sent to both " + pair.getStudent().getName() + " and " + pair.getMentor().getName() + ".");
            }

            // --- 7. cancelSession() Denied (Already cancelled) ---
            writer.println("\n=== 7. Cancel Denied (Already Cancelled) ===");
            session.cancelSession(earlyForSlot2);
            if ("Cancelled".equalsIgnoreCase(session.getStatus())) {
                writer.println("Cancellation denied: Session is already cancelled.");
            }

        } catch (IOException e) {
            System.out.println("Error writing output file: " + e.getMessage());
        }
    }
}