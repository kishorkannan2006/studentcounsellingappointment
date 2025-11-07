public class Validator {
    public static boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.endsWith(".com");
    }

    public static boolean isValidTime(String time) {
        // simple format check (hh:mm AM/PM)
        return time.matches("^(0?[1-9]|1[0-2]):[0-5][0-9]\\s?(AM|PM)$");
    }

    public static boolean isValidDate(String date) {
        // simple format check (dd/mm/yyyy)
        return date.matches("^(0?[1-9]|[12][0-9]|3[01])/(0?[1-9]|1[012])/\\d{4}$");
    }
}
