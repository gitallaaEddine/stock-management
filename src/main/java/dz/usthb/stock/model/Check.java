package dz.usthb.stock.model;

import java.math.BigDecimal;
import dz.usthb.stock.exception.ValidationException;

/** Pure Fabrication: the validation rules shared by all entities. */
public final class Check {
    private Check() { }

    public static String notBlank(String value, String field) {
        if (value == null || value.isBlank()) throw new ValidationException(field + " must not be empty");
        return value.trim();
    }

    public static int positive(int value, String field) {
        if (value <= 0) throw new ValidationException(field + " must be greater than 0");
        return value;
    }

    public static int notNegative(int value, String field) {
        if (value < 0) throw new ValidationException(field + " must not be negative");
        return value;
    }

    public static BigDecimal notNegative(BigDecimal value, String field) {
        if (value == null || value.signum() < 0) throw new ValidationException(field + " must not be negative");
        return value;
    }

    public static String email(String value) {
        String v = notBlank(value, "Email");
        if (!v.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) throw new ValidationException("Invalid email: " + v);
        return v;
    }

    public static String phone(String value) {
        String v = notBlank(value, "Phone number");
        if (!v.matches("\\+?[0-9 ]{8,20}")) throw new ValidationException("Invalid phone number: " + v);
        return v;
    }
}
