package testproject;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

public class AggregatorTest {

    @Test
    public void testInitialState() {
        Aggregator agr = new Aggregator();
        assertThat(agr.getSum()).isZero();
    }

    @Test
    public void testSingleAddition() {
        Aggregator agr = new Aggregator();
        double val = 20;
        agr.addValue(val);
        assertThat(agr.getSum()).isEqualTo(val);
    }

    @Test
    public void testMultipleAdditions() {
        Aggregator agr = new Aggregator();
        double val = 15;
        agr.addValue(val);
        agr.addValue(val);
        assertThat(agr.getSum()).isEqualTo(val * 2);
    }

    @Test
    void testReset() {
        Aggregator agg = new Aggregator();
        agg.addValue(10.5); 
        assertEquals("Сумма должна быть 10.5", 10.5, agg.getSum(), 0.001); 
    
        agg.reset();
        assertEquals("Сумма должна сброситься до 0", 0.0, agg.getSum(), 0.001);
    }
}
