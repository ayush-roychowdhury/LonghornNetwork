import java.util.*;

/**
 * Represents a generic student in the Longhorn Network.
 * Stores demographic information, academic attributes,
 * roommate preferences, and previous internships.
 */
public abstract class Student {
    protected String name;
    protected int age;
    protected String gender;
    protected int year;
    protected String major;
    protected double gpa;
    protected List<String> roommatePreferences;
    protected List<String> previousInternships;

    /**
     * Computes the connection strength between this student
     * and another based on shared attributes.
     *
     * @param other the other student
     * @return connection strength as an integer value
     */
    public abstract int calculateConnectionStrength(Student other);
}
