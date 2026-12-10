package mentorship;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class SessionTest {

    private Student student;
    private Mentor mentor;
    private MentorshipPair pair;
    private Session session;
    private AvailabilitySlot slot1;
    private AvailabilitySlot slot2;
    private AvailabilitySlot slot3;

    @Before
    public void setUp() {
        student = new Student(1, "Sara", "CS", "A", "Improve Java");
        mentor = new Mentor(2, "Dr. Ahmed", "Software Engineering", "PhD");
        pair = new MentorshipPair(101, student, mentor);
        slot1 = new AvailabilitySlot(LocalDate.of(2026, 12, 20), LocalTime.of(14, 0), LocalTime.of(15, 0));
        slot2 = new AvailabilitySlot(LocalDate.of(2026, 12, 22), LocalTime.of(16, 0), LocalTime.of(17, 0));
        slot3 = new AvailabilitySlot(LocalDate.of(2026, 12, 23), LocalTime.of(10, 0), LocalTime.of(11, 0));
        slot3.markSlotBooked();
        session = new Session(pair, slot1);
        slot1.markSlotBooked();
    }


    /**
     * Test of canChange method, of class Session.
     */
    @Test
    public void testCanChangeMoreThan12Hours() {

        LocalDateTime now = LocalDateTime.of(2026, 12, 19, 14, 0);
        assertTrue(session.canChange(now));

    }

    @Test
    public void testCanChangeLessThan12Hours() {

        LocalDateTime now = LocalDateTime.of(2026, 12, 20, 12, 0);
        assertFalse(session.canChange(now));

    }

    /**
     * Test of updateSession method, of class Session.
     */
    @Test
    public void testRescheduleMoreThan12Hours() {

        LocalDateTime now = LocalDateTime.of(2026, 12, 19, 14, 0);
        session.updateSession(slot2, now);
        assertEquals(slot2, session.getSlot());
        assertEquals("Available", slot1.getStatus());
        assertEquals("Booked", slot2.getStatus());

    }

    @Test
    public void testRescheduleLessThan12Hours() {

        LocalDateTime now = LocalDateTime.of(2026, 12, 20, 9, 0);
        session.updateSession(slot2, now);
        assertEquals(slot1, session.getSlot());
        assertEquals("Booked", slot1.getStatus());
        assertEquals("Available", slot2.getStatus());

    }

    @Test
    public void testRescheduleSlotAlreadyBooked() {

        LocalDateTime now = LocalDateTime.of(2026, 12, 19, 14, 0);
        session.updateSession(slot3, now);

        assertEquals(slot1, session.getSlot());
        assertEquals("Booked", slot1.getStatus());
        assertEquals("Booked", slot3.getStatus());
    }

    /**
     * Test of cancelSession method, of class Session.
     */
    @Test
    public void testCancelMoreThan12Hours() {

        LocalDateTime now = LocalDateTime.of(2026, 12, 18, 9, 0);
        session.cancelSession(now);
        assertEquals("Cancelled", session.getStatus());
        assertEquals("Available", slot1.getStatus());

    }

    @Test
    public void testCancelLessThan12Hours() {

        LocalDateTime now = LocalDateTime.of(2026, 12, 20, 10, 0);
        session.cancelSession(now);
        assertEquals("Scheduled", session.getStatus());
        assertEquals("Booked", slot1.getStatus());

    }

    @Test
    public void testCancelAlreadyCancelledSession() {

        LocalDateTime now = LocalDateTime.of(2026, 12, 19, 14, 0);

        session.cancelSession(now);
        assertFalse(session.canChange(now));

        session.cancelSession(now);
        assertEquals("Cancelled", session.getStatus());
        assertEquals("Available", slot1.getStatus());

    }

}
