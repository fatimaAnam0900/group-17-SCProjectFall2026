package model;

public class Session {

    private static final int DEFAULT_USER_ID = 1;
    private static User currentUser;

    public static void setUser(User user) { currentUser = user; }
    public static User getUser()          { return currentUser; }
    public static void clear()            { currentUser = null; }

    public static int getUserId() {
        return currentUser != null ? currentUser.getUserId() : DEFAULT_USER_ID;
    }

    public static void logout() { currentUser = null; }
}
