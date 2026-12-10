package mentorship;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Function4Demo {

    // small user class just for this demo
    static class DemoUser extends User {
        DemoUser(int id, String name) {
            super(id, name);
        }
    }

    static List<String> lines = new ArrayList<>();

    // prints on the screen and keeps the line for the output file
    static void say(String text) {
        System.out.println(text);
        lines.add(text);
    }

    static Strike giveStrike(User user) {
        Strike strike = new Strike(user, LocalDateTime.now());
        user.receiveStrike(strike);
        say(user.getName() + " missed a session. Active strikes: "
                + user.getActiveStrikes() + ", account: " + user.getAccountStatus());
        return strike;
    }

    static Appeal sendAppeal(Strike strike, String reason, List<Appeal> all) {
        Appeal appeal = new Appeal(strike, reason);
        try {
            appeal.submitAppeal();
            all.add(appeal);
            say(strike.getUser().getName() + " sent an appeal: \"" + reason + "\"");
        } catch (RuntimeException e) {
            say("Appeal not accepted: " + e.getMessage());
        }
        return appeal;
    }

    public static void main(String[] args) {
        Administrator admin = new Administrator(1, "Admin");
        User student = new DemoUser(2, "Lama");
        User mentor = new DemoUser(3, "Dr. Huda");
        List<Appeal> allAppeals = new ArrayList<>();

        say("--- 1. The student misses 3 sessions ---");
        Strike s1 = giveStrike(student);
        giveStrike(student);
        giveStrike(student);

        say("");
        say("--- 2. The student appeals the first strike ---");
        Appeal a1 = sendAppeal(s1, "I was in the hospital", allAppeals);
        say("Pending appeals: " + admin.viewPendingAppeals(allAppeals).size());

        say("");
        say("--- 3. The admin approves it ---");
        admin.approveAppeal(a1, "Hospital letter checked");
        say("Strike status: " + s1.getStatus());
        say("Active strikes: " + student.getActiveStrikes()
                + ", account: " + student.getAccountStatus());

        say("");
        say("--- 4. The mentor misses a session and appeals, the admin rejects ---");
        Strike s2 = giveStrike(mentor);
        Appeal a2 = sendAppeal(s2, "Traffic accident", allAppeals);
        admin.rejectAppeal(a2, "No proof was attached");
        say("Appeal status: " + a2.getStatus() + ", strike status: " + s2.getStatus());

        say("");
        say("--- 5. An appeal with an empty reason ---");
        sendAppeal(s2, "   ", allAppeals);

        // write everything to a file for the report
        try (PrintWriter out = new PrintWriter("function4_output.txt")) {
            for (String line : lines) {
                out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Could not write the output file.");
        }
    }
}