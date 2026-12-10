package mentorship;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

//Function 4: Strike Appeal and Review
public class Function4Test {
    static final LocalDateTime NOW = LocalDateTime.of(2026, 12, 10, 9, 0);

    Student student;
    Mentor mentor;
    Administrator admin;
    MentorshipPair pair;
    Session session;

    @Before
    public void setUp() {
        student = new Student(1, "Student", "IT", "3.5", "Learn Java");
        mentor = new Mentor(2, "Mentor", "Engineer", "Java");
        admin = new Administrator(3, "Admin");
        pair = new MentorshipPair(1, student, mentor);
        session = new Session(pair, null); 
    }

    public static void main(String[] args) throws Exception {
        Method[] methods = Function4Test.class.getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName));
        int passed = 0;
        int failed = 0;
        for (Method m : methods) {
            boolean isTest = !Modifier.isPrivate(m.getModifiers()) && !Modifier.isStatic(m.getModifiers())
                    && m.getParameterCount() == 0 && !m.isSynthetic() && !m.getName().equals("setUp");
            if (!isTest) {
                continue;
            }
            Function4Test t = new Function4Test();
            try {
                t.setUp();
                m.invoke(t);
                passed++;
                System.out.println("PASS  " + m.getName());
            } catch (InvocationTargetException e) {
                failed++;
                System.out.println("FAIL  " + m.getName() + "  ->  " + e.getCause());
            }
        }
        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
    }


    private interface Action {
        void run() throws Exception;
    }

    private static void fail(String message) {
        throw new AssertionError(message);
    }

    private static void assertEquals(long expected, long actual) {
        if (expected != actual) {
            fail("expected " + expected + " but was " + actual);
        }
    }

    private static void assertEquals(Object expected, Object actual) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            fail("expected " + expected + " but was " + actual);
        }
    }

    private static void assertSame(Object expected, Object actual) {
        if (expected != actual) {
            fail("expected the same object");
        }
    }

    private static void assertTrue(boolean condition) {
        if (!condition) {
            fail("expected true");
        }
    }

    private static void assertFalse(boolean condition) {
        if (condition) {
            fail("expected false");
        }
    }

    private static void assertThrows(Class<? extends Throwable> expected, Action action) {
        try {
            action.run();
        } catch (Throwable t) {
            if (expected.isInstance(t)) {
                return;
            }
            fail("expected " + expected.getSimpleName() + " but got " + t);
        }
        fail("expected " + expected.getSimpleName() + " but nothing was thrown");
    }


    private Strike giveStrike(User user) {
        Strike strike = new Strike(user, NOW);
        user.receiveStrike(strike);
        return strike;
    }

    private Appeal submitAppeal(Strike strike, String reason) {
        Appeal appeal = new Appeal(strike, reason);
        appeal.submitAppeal();
        return appeal;
    }

    private void missSession(boolean studentMisses, boolean mentorMisses) {
        new Session(pair, null).recordAttendance(studentMisses ? "Missed" : "Attended",
                                                 mentorMisses ? "Missed" : "Attended");
    }

    // User strike counting and the 3-strike block 

    @Test
    public void newAccountIsActiveWithNoStrikes() {
        assertEquals("Active", student.getAccountStatus());
        assertFalse(student.isBlocked());
        assertEquals(0, student.getActiveStrikes());
    }

    @Test
    public void receivingAStrikeRaisesTheActiveCount() {
        giveStrike(student);

        assertEquals(1, student.getActiveStrikes());
        assertEquals(1, student.getStrikes().size());
    }

    @Test
    public void twoStrikesDoNotBlockTheAccount() {
        giveStrike(student);
        giveStrike(student);

        assertEquals(2, student.getActiveStrikes());
        assertFalse(student.isBlocked());
    }

    @Test
    public void thirdStrikeBlocksTheAccount() {
        giveStrike(student);
        giveStrike(student);
        giveStrike(student);

        assertEquals(3, student.getActiveStrikes());
        assertEquals("Blocked", student.getAccountStatus());
        assertTrue(student.isBlocked());
    }

    @Test
    public void removedStrikeNoLongerCounts() {
        Strike first = giveStrike(student);
        giveStrike(student);

        first.removeStrike();

        assertEquals(1, student.getActiveStrikes());
        assertEquals(2, student.getStrikes().size()); // the record is kept, only its status changes
    }

    @Test
    public void unblockAccountMakesTheAccountActiveAgain() {
        student.blockAccount();
        assertTrue(student.isBlocked());

        student.unblockAccount();

        assertEquals("Active", student.getAccountStatus());
    }

    @Test
    public void strikesBelongToOneUserOnly() {
        giveStrike(student);

        assertEquals(0, mentor.getActiveStrikes());
    }

    @Test
    public void strikeListCannotBeChangedFromOutside() {
        Strike strike = giveStrike(student);

        assertThrows(UnsupportedOperationException.class, () -> student.getStrikes().add(strike));
    }

    // Session.recordAttendance() who gets a strike 

    @Test
    public void attendedSessionIssuesNoStrikes() {
        session.recordAttendance("Attended", "Attended");

        assertEquals(0, student.getActiveStrikes());
        assertEquals(0, mentor.getActiveStrikes());
        assertEquals("Completed", session.getStatus());
        assertEquals("Attended", session.getStudentAttendance());
        assertEquals("Attended", session.getMentorAttendance());
    }

    @Test
    public void studentWhoMissesGetsOneStrikeAndMentorGetsNone() {
        session.recordAttendance("Missed", "Attended");

        assertEquals(1, student.getActiveStrikes());
        assertEquals(0, mentor.getActiveStrikes());
    }

    @Test
    public void mentorWhoMissesGetsOneStrikeAndStudentGetsNone() {
        session.recordAttendance("Attended", "Missed");

        assertEquals(1, mentor.getActiveStrikes());
        assertEquals(0, student.getActiveStrikes());
    }

    @Test
    public void bothMissingGivesEachOneStrike() {
        session.recordAttendance("Missed", "Missed");

        assertEquals(1, student.getActiveStrikes());
        assertEquals(1, mentor.getActiveStrikes());
        assertEquals(2, session.getStrikes().size());
    }

    @Test
    public void strikeIsLinkedToTheRightUserAndSession() {
        session.recordAttendance("Missed", "Attended");

        assertEquals(1, session.getStrikes().size());
        assertSame(student, session.getStrikes().get(0).getUser());
        assertEquals("Active", session.getStrikes().get(0).getStatus());
    }

    @Test
    public void invalidAttendanceValueIsRejectedAndNothingChanges() {
        assertThrows(IllegalArgumentException.class, () -> session.recordAttendance("Late", "Attended"));
        assertThrows(IllegalArgumentException.class, () -> session.recordAttendance("Attended", null));

        assertEquals("Scheduled", session.getStatus());
        assertEquals(0, student.getActiveStrikes());
        assertEquals(0, mentor.getActiveStrikes());
    }

    @Test
    public void attendanceCannotBeRecordedTwice() {
        session.recordAttendance("Missed", "Attended");

        assertThrows(IllegalStateException.class, () -> session.recordAttendance("Attended", "Attended"));
        assertEquals(1, student.getActiveStrikes()); // no second strike
    }

    @Test
    public void cancelledSessionCannotBeMarked() {
        session.setStatus("Cancelled");

        assertThrows(IllegalStateException.class, () -> session.recordAttendance("Missed", "Attended"));
        assertEquals(0, student.getActiveStrikes());
    }

    @Test
    public void thirdMissedSessionBlocksTheStudent() {
        missSession(true, false);
        missSession(true, false);
        assertFalse(student.isBlocked());

        missSession(true, false);

        assertEquals(3, student.getActiveStrikes());
        assertTrue(student.isBlocked());
        assertFalse(mentor.isBlocked());
    }

    // Appeal submitting

    @Test
    public void submittedAppealIsPendingAndStrikeStaysActive() {
        Strike strike = giveStrike(student);

        Appeal appeal = submitAppeal(strike, "I was ill");

        assertEquals("Pending", appeal.getStatus());
        assertEquals("Active", strike.getStatus());
        assertEquals(1, student.getActiveStrikes());
    }

    @Test
    public void mentorCanAppealToo() {
        Strike strike = giveStrike(mentor);

        Appeal appeal = submitAppeal(strike, "Family emergency");

        assertEquals("Pending", appeal.getStatus());
    }

    @Test
    public void appealNeedsAReason() {
        Strike strike = giveStrike(student);

        assertThrows(IllegalArgumentException.class, () -> submitAppeal(strike, ""));
        assertThrows(IllegalArgumentException.class, () -> submitAppeal(strike, "   "));
        assertThrows(IllegalArgumentException.class, () -> submitAppeal(strike, null));
    }

    @Test
    public void onlyOnePendingAppealPerStrike() {
        Strike strike = giveStrike(student);
        submitAppeal(strike, "First");

        assertThrows(IllegalStateException.class, () -> submitAppeal(strike, "Second"));
    }

    @Test
    public void cannotAppealAStrikeThatIsAlreadyRemoved() {
        Strike strike = giveStrike(student);
        strike.removeStrike();

        assertThrows(IllegalStateException.class, () -> submitAppeal(strike, "Too late"));
    }

    // Administrator reviewing

    @Test
    public void approvingRemovesTheStrike() {
        Strike strike = giveStrike(student);
        Appeal appeal = submitAppeal(strike, "I was ill");

        admin.approveAppeal(appeal, "Medical note provided");

        assertEquals("Approved", appeal.getStatus());
        assertEquals("Removed", strike.getStatus());
        assertEquals(0, student.getActiveStrikes());
        assertEquals("Medical note provided", appeal.getJustification());
        assertSame(admin, appeal.getReviewedBy());
    }

    @Test
    public void rejectingKeepsTheStrikeActive() {
        Strike strike = giveStrike(student);
        Appeal appeal = submitAppeal(strike, "Overslept");

        admin.rejectAppeal(appeal, "No valid reason");

        assertEquals("Rejected", appeal.getStatus());
        assertEquals("Active", strike.getStatus());
        assertEquals(1, student.getActiveStrikes());
    }

    @Test
    public void verdictNeedsAJustification() {
        Appeal appeal = submitAppeal(giveStrike(student), "Reason");

        assertThrows(IllegalArgumentException.class, () -> admin.approveAppeal(appeal, ""));
        assertThrows(IllegalArgumentException.class, () -> admin.rejectAppeal(appeal, "  "));
        assertEquals("Pending", appeal.getStatus());
    }

    @Test
    public void appealCannotBeDecidedTwice() {
        Appeal appeal = submitAppeal(giveStrike(student), "Reason");
        admin.rejectAppeal(appeal, "No");

        assertThrows(IllegalStateException.class, () -> admin.approveAppeal(appeal, "Changed my mind"));
        assertEquals("Rejected", appeal.getStatus());
    }

    @Test
    public void newAppealAllowedAfterRejection() {
        Strike strike = giveStrike(student);
        admin.rejectAppeal(submitAppeal(strike, "First"), "No");

        Appeal second = submitAppeal(strike, "With evidence");

        assertEquals("Pending", second.getStatus());
    }

    @Test
    public void adminSeesOnlyPendingAppeals() {
        Appeal decided = submitAppeal(giveStrike(student), "One");
        Appeal pending = submitAppeal(giveStrike(student), "Two");
        admin.rejectAppeal(decided, "No");

        List<Appeal> result = admin.viewPendingAppeals(Arrays.asList(decided, pending));
        assertEquals(1, result.size());
        assertSame(pending, result.get(0));
    }

    // Block and unblock through appeals

    @Test
    public void approvedAppealBelowThreeUnblocksTheAccount() {
        Strike first = giveStrike(student);
        giveStrike(student);
        giveStrike(student);
        assertTrue(student.isBlocked());

        admin.approveAppeal(submitAppeal(first, "I was ill"), "Accepted");

        assertEquals(2, student.getActiveStrikes());
        assertFalse(student.isBlocked());
    }

    @Test
    public void rejectedAppealLeavesTheAccountBlocked() {
        Strike first = giveStrike(student);
        giveStrike(student);
        giveStrike(student);

        admin.rejectAppeal(submitAppeal(first, "Please"), "Denied");

        assertTrue(student.isBlocked());
    }


    @Test
    public void fullFlowMissThreeSessionsGetBlockedAppealAndGetUnblocked() {
        missSession(true, false);
        missSession(true, false);
        missSession(true, false);
        assertTrue(student.isBlocked());

        Strike strike = student.getStrikes().get(0);
        Appeal appeal = submitAppeal(strike, "Hospital stay");
        assertEquals("Pending", appeal.getStatus());
        assertTrue(student.isBlocked()); // still blocked while the appeal is pending

        admin.approveAppeal(appeal, "Hospital letter checked");

        assertEquals("Approved", appeal.getStatus());
        assertEquals("Removed", strike.getStatus());
        assertEquals(2, student.getActiveStrikes());
        assertFalse(student.isBlocked());
    }
}