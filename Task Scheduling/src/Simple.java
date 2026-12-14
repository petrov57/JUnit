import java.math.BigDecimal;

public class Simple implements Task {
    private BigDecimal euros;
    private int days;

    public Simple(BigDecimal euros, int days) {
        this.euros = euros;
        this.days = days;
    }

    public BigDecimal costInEuros() {
        return euros;
    }

    public int durationInDays() {
        return days;
    }}
