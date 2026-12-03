
import org.example.Item;
import org.junit.Test;
import static org.junit.Assert.*;

public class Item_Test {
    // BVA looks at -1.0, 0, and  1.0 for unit price
    // Expected values are IllegalArg for -1 and 0  and success for 1
    @Test
    public void testBoundaryValues() {

        double[] invalidPrices = {-1.0, 0.0};

        for (double price : invalidPrices) {
            try {
                new Item("01", "ELECTRONICS", price, false);
                fail("Expected IllegalArgumentException for price = " + price);
            } catch (IllegalArgumentException e) {
                // expected
            }
        }
        Item item = new Item("01", "ELECTRONICS", 1.0, false);

        assertEquals(1.0, item.getUnitPrice(), 0.001);
    }

    // EQ Tests looking at 10.00 99.00 and -10.0
    //passes for 10 and 99 fails for -10.0
    @Test
    public void testEquivalencePartitions() {

        double[] validPrices = {10.00, 99.00};

        for (double price : validPrices) {
            Item item = new Item("01", "ELECTRONICS", price, false);
            assertEquals(price, item.getUnitPrice(), 0.001);
        }

        try {
            new Item("SKU001", "ELECTRONICS", -10.00, false);
            fail("Expected IllegalArgumentException");

        } catch (IllegalArgumentException e) {
            // expected
        }
    }
}