import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class FizzBuzzTest {

    @Test
    public void shouldReturnFizzWhenNumberIsDivisibleBy3() {
        assertEquals("Fizz", FizzBuzz.getResult(3));
    }

    @Test
    public void shouldReturnBuzzWhenNumberIsDivisibleBy5() {
        assertEquals("Buzz", FizzBuzz.getResult(5));
    }

    @Test
    public void shouldReturnFizzBuzzWhenNumberIsDivisibleBy3And5() {
        assertEquals("FizzBuzz", FizzBuzz.getResult(15));
    }

    @Test
    public void shouldReturnNumberWhenNotDivisibleBy3Or5() {
        assertEquals("7", FizzBuzz.getResult(7));
    }
}