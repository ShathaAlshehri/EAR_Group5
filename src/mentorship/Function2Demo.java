
package mentorship;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
public class Function2Demo {
    
    static List<String> lines = new ArrayList<>();
    
    static void say(String text){
        System.out.println(text);
        lines.add(text);
    }
    
    public static void main(String[] args){
        Mentor mentor = new Mentor(2457, "Huda", "IT", "PhD");
        Student student = new Student(6234, "Sara", "CS", "4.8", "University admission");
        Student unassignStudent = new Student(5100, "Lana", "IS", "3.8", "University admission");
        Student blookedStudent = new Student(1452, "Noura", "CS", "4.3", "University admission");
        MentorshipPair pair = new MentorshipPair(1, student, mentor);
        student.setMentorshipPair(pair);
        
        MentorshipPair blookedPair = new MentorshipPair(2, blookedStudent, mentor);
        blookedStudent.setMentorshipPair(blookedPair);
        blookedStudent.blockAccount();
        
        AvailabilitySlot slot1 = mentor.addAvailability(LocalDate.now().plusDays(1), LocalTime.of(10,0), LocalTime.of(11, 0));
        AvailabilitySlot slot2 = mentor.addAvailability(LocalDate.now().plusDays(2), LocalTime.of(13,0), LocalTime.of(14, 0));
        AvailabilitySlot bookedSlot = mentor.addAvailability(LocalDate.now().plusDays(3), LocalTime.of(11,0), LocalTime.of(12, 0));
        bookedSlot.markSlotBooked();
        
        say("1--- Valid student views available slots");
        List<AvailabilitySlot> available = student.viewAvailableSlots();
        say("Returned slots count: " + available.size());
        for(AvailabilitySlot s : available){
            say("- " + s.getDate() + " | " + s.getStartTime() + " - " + s.getEndTime() + " | " + s.getStatus());
        }
        
        say("2--- mentor has no open slots");
        Mentor emptyMentor = new Mentor(2790, "Amal", "IT", "PhD");
        Student studentNoSlots = new Student(6231, "Sara", "CS", "4.1", "University admission");
        studentNoSlots.setMentorshipPair(new MentorshipPair(3, studentNoSlots, emptyMentor));
        try{
            studentNoSlots.viewAvailableSlots();
        }
        catch(IllegalStateException e){
            say("cought expected exception: " + e.getMessage());
        }
        
        say("3--- Student with no assigned mentor views slots: ");
        try{
            unassignStudent.viewAvailableSlots();
        }
        catch(IllegalStateException e){
            say("cought expected exception: " + e.getMessage());
            
        }
        
        say("4--- Blooked student views slots: ");
        try{
            blookedStudent.viewAvailableSlots();
        }
        catch(IllegalStateException e){
            say("cought expected exception: " + e.getMessage());
        }
        
        say("5--- Valid student books an available future slot: ");
        Session session = student.bookSession(slot1);
        say("Student status: " + session.getStatus());
        say("Session status: " + session.getStatus());
        say("Slot 1 status after booking: " + slot1.getStatus());
        say("Pair session count: " + pair.getSessions().size());
        
        say("6--- Student tries to book an already booked slit: ");
        try{
            student.bookSession(slot1);
        }
        catch(IllegalStateException e){
            say("cought expected exception: " + e.getMessage());
        }
        
        say("7--- Student tries to book a slot in the past: ");
               AvailabilitySlot pastSlot = new AvailabilitySlot(LocalDate.now().minusDays(1), LocalTime.of(9, 0), LocalTime.of(10, 0));
               try{
                   student.bookSession(pastSlot);
               }
               catch(IllegalArgumentException e){
                   say("cought expected exception: " + e.getMessage());
               }
        
        say("8--- Blooked student tries to book");
        try{
            blookedStudent.bookSession(slot2);
        }
        catch(IllegalStateException e){
            say("cought expected exception: " + e.getMessage());
        }
        
        
        
        try(PrintWriter out = new PrintWriter("function2_output.txt")){
            for (String line : lines) {
                out.println(line);
            }
        }
        catch(IOException e){
            System.out.println("Could not write the output file");
        }
    }
}
