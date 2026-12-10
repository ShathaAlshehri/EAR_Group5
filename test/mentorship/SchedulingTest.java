/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mentorship;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 *
 * @author shath
 */
public class SchedulingTest {
    
    @Test
    public void testViewAvailableSlots(){
        Mentor mentor = new Mentor(1456, "Sarah", "IT", "PhD");
        Student student = new Student(2467, "Lana", "CS", "4.8", "University admission");
        MentorshipPair pair = new MentorshipPair(1, student, mentor);
        student.setMentorshipPair(pair);
        
        AvailabilitySlot futureSlot = new AvailabilitySlot(LocalDate.now().plusDays(1), LocalTime.of(10, 0), LocalTime.of(11, 0));
        AvailabilitySlot bookedSlot = new AvailabilitySlot(LocalDate.now().plusDays(1), LocalTime.of(13, 0), LocalTime.of(14, 0));
        bookedSlot.setStatus("booked");
        AvailabilitySlot pastSlot = new AvailabilitySlot(LocalDate.now().minusDays(1), LocalTime.of(11, 0), LocalTime.of(12, 0));
        
        mentor.getAvailabilitySlots().add(futureSlot);
        mentor.getAvailabilitySlots().add(bookedSlot);
        mentor.getAvailabilitySlots().add(pastSlot);
        
        List<AvailabilitySlot> available = student.viewAvailableSlots();
        assertEquals(1, available.size());
        assertEquals(futureSlot, available.get(0));
    }
    
    @Test 
    public void testBookSessionSuccess(){
        Mentor mentor = new Mentor(1456, "Sarah", "IT", "PhD");
        Student student = new Student(2467, "Lana", "CS", "4.8", "University admission");
        MentorshipPair pair = new MentorshipPair(1, student, mentor);
        student.setMentorshipPair(pair);
        
        AvailabilitySlot slot = new AvailabilitySlot(LocalDate.now().plusDays(1), LocalTime.of(10, 0), LocalTime.of(11, 0));
        mentor.getAvailabilitySlots().add(slot);
        
        Session session = student.bookSession(slot);
        assertEquals("Scheduled", session.getStatus());
        assertEquals("Booked", slot.getStatus());
        assertEquals(1, pair.getSessions().size());
    }
    
    @Test(expected = IllegalStateException.class)
    public void testBookBookedSlot(){
        Mentor mentor = new Mentor(1456, "Sarah", "IT", "PhD");
        Student student1 = new Student(2467, "Lana", "CS", "4.8", "University admission");
        Student student2 = new Student(2468, "Noura", "IT", "4.5", "University admission");
        MentorshipPair pair1 = new MentorshipPair(1, student1, mentor);
        MentorshipPair pair2 = new MentorshipPair(2, student2, mentor);
        student1.setMentorshipPair(pair1);
        student2.setMentorshipPair(pair2);
        
        AvailabilitySlot slot = new AvailabilitySlot(LocalDate.now().plusDays(1), LocalTime.of(10, 0), LocalTime.of(11, 0));
        mentor.getAvailabilitySlots().add(slot);
        student1.bookSession(slot);
        student2.bookSession(slot);
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testBookPastSlot(){
        Mentor mentor = new Mentor(1456, "Sarah", "IT", "PhD");
        Student student = new Student(2467, "Lana", "CS", "4.8", "University admission");
        MentorshipPair pair = new MentorshipPair(1, student, mentor);
        student.setMentorshipPair(pair);
        
        AvailabilitySlot pastSlot = new AvailabilitySlot(LocalDate.now().minusDays(1), LocalTime.of(10, 0), LocalTime.of(11, 0));
        mentor.getAvailabilitySlots().add(pastSlot);
        student.bookSession(pastSlot);
    }
    
    @Test(expected = IllegalStateException.class)
    public void testViewSlotWithoutMentor(){
        Student unassignStudent = new Student(2454, "Lana", "CS", "3.8", "University admission");
        unassignStudent.viewAvailableSlots();
    }
}
