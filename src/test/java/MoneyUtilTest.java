import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class MoneyUtilTest {

    @Test
    public void testAdd() {
        assertEquals(15.0, MoneyUtil.add(10.0, 5.0), 0.001);
    }

    @Test
    public void testSubtract() {
        assertEquals(5.0, MoneyUtil.subtract(10.0, 5.0), 0.001);
    }

    @Test
    public void testMultiply() {
        assertEquals(50.0, MoneyUtil.multiply(10.0, 5.0), 0.001);
    }

    @Test
    public void testDivide() {
        assertEquals(2.0, MoneyUtil.divide(10.0, 5.0), 0.001);
    }
}
