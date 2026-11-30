import org.junit.jupiter.api.BeforeEach;

import java.math.BigDecimal;

public class SimpleTaskTest {
    private Simple task;

    @BeforeEach
    public void setUp() {
        task = new Simple(new BigDecimal("100"), 5);
    }
}

