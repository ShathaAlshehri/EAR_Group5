
package mentorship;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class MentorTest {
    
    private Mentor mentor;
    private LocalDate date;
    
    public MentorTest() {
    }
    
    @Before
    public void setUp() {
        mentor = new Mentor(1, "Ahmed", "IT", "Java");
        date = LocalDate.now().plusDays(1);
    }

    @Test
    public void testAddAvailability() {
        AvailabilitySlot slot = mentor.addAvailability(date, 
                LocalTime.of(10, 0), 
                LocalTime.of(11, 0));
        
        assertNotNull(slot);
        assertEquals(1, mentor.getAvailabilitySlots().size());
        assertEquals("Available", slot.getStatus());
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testInvalidTime() {
        mentor.addAvailability(date,
                LocalTime.of(11, 0),
                LocalTime.of(10, 0));
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testPastDate() {
        mentor.addAvailability(LocalDate.now().minusDays(1),
                LocalTime.of(10, 0),
                LocalTime.of(11, 0));
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testNullDate() {
        mentor.addAvailability(null,
                LocalTime.of(10, 0),
                LocalTime.of(11, 0));
    }
    
    @Test(expected = IllegalArgumentException.class)
    public void testOverlappingSlots() {
        mentor.addAvailability(date,
                LocalTime.of(10, 0),
                LocalTime.of(11, 0));

        mentor.addAvailability(date,
                LocalTime.of(10, 30),
                LocalTime.of(11, 30));
    }
    
    
    @Test
    public void testRemoveSlot() {
        AvailabilitySlot slot = mentor.addAvailability(date,
                LocalTime.of(10, 0),
                LocalTime.of(11, 0));

        assertTrue(mentor.removeSlot(slot));
        assertTrue(mentor.getAvailabilitySlots().isEmpty());
    }
    
    @Test
    public void testRemoveBookedSlot() {
        AvailabilitySlot slot = mentor.addAvailability(date,
                LocalTime.of(10, 0),
                LocalTime.of(11, 0));

        slot.markSlotBooked();

        assertFalse(mentor.removeSlot(slot));
        assertEquals(1, mentor.getAvailabilitySlots().size());
    }
    
    @Test
    public void testRemoveNonExistingSlot() {
        AvailabilitySlot slot = new AvailabilitySlot(date,
                LocalTime.of(10, 0),
                LocalTime.of(11, 0));

        assertFalse(mentor.removeSlot(slot));
    }

    @Test
    public void testGetAvailableSlots() {
        AvailabilitySlot slot1 = mentor.addAvailability(date,
                LocalTime.of(10, 0),
                LocalTime.of(11, 0));

        AvailabilitySlot slot2 = mentor.addAvailability(date,
                LocalTime.of(12, 0),
                LocalTime.of(13, 0));

        slot2.markSlotBooked();

        List<AvailabilitySlot> availableSlots =
                mentor.getAvailableSlots();

        assertEquals(1, availableSlots.size());
        assertTrue(availableSlots.contains(slot1));
        assertFalse(availableSlots.contains(slot2));
    }

    @Test
    public void testGetAvailabilitySlots() {
        mentor.addAvailability(date,
                LocalTime.of(10, 0),
                LocalTime.of(11, 0));

        assertEquals(1, mentor.getAvailabilitySlots().size());
    }
    
}
