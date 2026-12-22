/** Minimal stand-in for the data class that the course provides. */
public class Loan {

    public final String name;
    public final int daysOverdue;

    public Loan(String name, int daysOverdue) {
        this.name = name;
        this.daysOverdue = daysOverdue;
    }
}
