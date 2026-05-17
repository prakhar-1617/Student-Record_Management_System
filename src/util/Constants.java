package util;

/** Application-wide constants */
public class Constants {

    private Constants() {} // Prevent instantiation

    public static final String APP_NAME = "Student Record Management System";
    public static final String VERSION  = "1.0.0";
    public static final String AUTHOR   = "Prakhar Kumar";

    public static final String LINE_BORDER =
            "╔══════════════════════════════════════════════╗";
    public static final String LINE_MID =
            "╠══════════════════════════════════════════════╣";
    public static final String LINE_BOTTOM =
            "╚══════════════════════════════════════════════╝";

    // DB property keys
    public static final String DB_URL      = "db.url";
    public static final String DB_USER     = "db.user";
    public static final String DB_PASSWORD = "db.password";
    public static final String DB_DRIVER   = "db.driver";
}
