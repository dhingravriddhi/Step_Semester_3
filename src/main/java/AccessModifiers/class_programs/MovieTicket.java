package main.java.AccessModifiers.class_programs;

class AccessChecker {
static String classifyAccess(String fieldModifier, String accessorContext) {
    if (accessorContext.equals("SAME_CLASS")) {
        return "ALLOWED";
    }
    if (fieldModifier.equals("private")) {
        return "DENIED";
    }
    if (accessorContext.equals("SAME_PACKAGE")) {
        return "ALLOWED";
    }
    if (fieldModifier.equals("public")) {
        return "ALLOWED";
    }
    return "DENIED";
}
static String summarizeBatch(String[][] attempts) {
    int allowed = 0;
    int denied = 0;
    for (String[] attempt : attempts) {
        if (classifyAccess(attempt[0], attempt[1]).equals("ALLOWED")) {
            allowed++;
        } else {
            denied++;
        }
    }
    return "Allowed: " + allowed + " | Denied: " + denied;
}
}
class MovieTicket {
private String seatNumber;
String screenId;              
protected double ticketPrice;
public String movieTitle;
}
