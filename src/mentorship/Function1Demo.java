package mentorship;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Function1Demo {

    static List<String> lines = new ArrayList<>();

    static void say(String text) {
        System.out.println(text);
        lines.add(text);
    }

    public static void main(String[] args) {

        Mentor mentor = new Mentor(1, "Dr. Huda",
                "Information Technology", "Software Engineering");

        LocalDate date = LocalDate.now().plusDays(1);

        say("--- 1. The mentor adds availability slots ---");

        AvailabilitySlot slot1 = mentor.addAvailability(
                date, LocalTime.of(10, 0), LocalTime.of(11, 0));

        AvailabilitySlot slot2 = mentor.addAvailability(
                date, LocalTime.of(12, 0), LocalTime.of(13, 0));

        say("First slot added successfully.");
        say("Second slot added successfully.");

        say("");
        say("--- 2. The mentor adds an overlapping slot ---");

        try {
            mentor.addAvailability(
                    date, LocalTime.of(10, 30), LocalTime.of(11, 30));
        } catch (IllegalArgumentException e) {
            say(e.getMessage());
        }

        say("");
        say("--- 3. The mentor adds a slot in the past ---");

        try {
            mentor.addAvailability(LocalDate.now().minusDays(1),
                    LocalTime.of(10, 0), LocalTime.of(11, 0));
        } catch (IllegalArgumentException e) {
            say(e.getMessage());
        }

        say("");
        say("--- 4. The mentor enters an invalid time ---");

        try {
            mentor.addAvailability(
                    date, LocalTime.of(15, 0), LocalTime.of(14, 0));
        } catch (IllegalArgumentException e) {
            say(e.getMessage());
        }

        say("");
        say("--- 5. The mentor views available slots ---");

        for (AvailabilitySlot slot : mentor.getAvailableSlots()) {
            say("Date: " + slot.getDate()
                    + ", Start: " + slot.getStartTime()
                    + ", End: " + slot.getEndTime()
                    + ", Status: " + slot.getStatus());
        }

        say("");
        say("--- 6. The mentor removes an available slot ---");

        say("Slot removed: " + mentor.removeSlot(slot1));
        say("Remaining available slots: "
                + mentor.getAvailableSlots().size());

        // Write the results to a file for the report
        try (PrintWriter out = new PrintWriter("function1_output.txt")) {
            for (String line : lines) {
                out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Could not write the output file.");
        }
    }
}
