
package mentorship;

import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;


public class AvailabilitySlotTest {
    
    private AvailabilitySlot slot;
    private LocalDate date;
    
    public AvailabilitySlotTest() {
    }
    
    @Before
    public void setUp() {
        date = LocalDate.now().plusDays(1);
        
        slot = new AvailabilitySlot(date,
                LocalTime.of(10, 0),
                LocalTime.of(11, 0));
    }

    @Test
    public void testCheckOverlap() {
        AvailabilitySlot other = new AvailabilitySlot(date,
                LocalTime.of(10, 30),
                LocalTime.of(11, 30));
        
        assertTrue(slot.checkOverlap(other));
    }
    
    @Test
    public void testNoOverlap(){
        AvailabilitySlot other = new AvailabilitySlot(date,
                LocalTime.of(12, 0),
                LocalTime.of(13, 0));
        
        assertFalse(slot.checkOverlap(other));
    }
    
    @Test
    public void testAdjacentSlots(){
        AvailabilitySlot other = new AvailabilitySlot(date,
                LocalTime.of(11, 0),
                LocalTime.of(12, 0));
        
        assertFalse(slot.checkOverlap(other));
    }
    
    @Test 
    public void testDifferentDates(){
        AvailabilitySlot other = new AvailabilitySlot(date.plusDays(1),
                LocalTime.of(10, 0),
                LocalTime.of(11, 0));
        
        assertFalse(slot.checkOverlap(other));
    }

    @Test
    public void testMarkSlotBooked() {
        slot.markSlotBooked();
        
        assertEquals("Booked", slot.getStatus());
    }
    
    @Test(expected = IllegalStateException.class)
    public void testAlreadyBooked(){
        slot.markSlotBooked();
        slot.markSlotBooked();
    }

    @Test
    public void testReleaseSlot() {
        slot.markSlotBooked();
        slot.releaseSlot();
        
        assertEquals("Available", slot.getStatus());
    }

    @Test
    public void testGetDate() {
        assertEquals(date, slot.getDate());
    }

    @Test
    public void testGetStartTime() {
        assertEquals(LocalTime.of(10, 0), slot.getStartTime());
    }

    @Test
    public void testGetEndTime() {
        assertEquals(LocalTime.of(11, 0), slot.getEndTime());
    }

    @Test
    public void testGetStatus() {
        assertEquals("Available", slot.getStatus());
    }

    @Test
    public void testSetStatus() {
        slot.setStatus("Booked");
        
        assertEquals("Booked", slot.getStatus());
    }
    
}
