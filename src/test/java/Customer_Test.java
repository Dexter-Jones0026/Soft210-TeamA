import org.example.Customer;
import org.example.CustomerTier;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public  class Customer_Test {

    //BVA for age tests 0, 120, the edge cases should both pass
    //also tests two invalid edge cases -1 amd 121 both fail
    @Test
    public void testAgeBoundaries() {

        int[] validAges = {0, 120};

        for (int age : validAges) {
            Customer customer = new Customer("01", age, CustomerTier.BRONZE, 100, false);
            assertEquals(age, customer.getAge());
        }

        int[] invalidAges = {-1, 121};

        for (int age : invalidAges) {
            try {
                new Customer("01", age, CustomerTier.BRONZE, 100, false);
                fail("Expected IllegalArgumentException for age = " + age);

            } catch (IllegalArgumentException e) {
                // expected
            }
        }
    }

    //EQ tests looking at middle values 50 and 25 should pass
    // looks at upper bounds 150 should fail
    @Test
    public void testAgeEquivalencePartitions() {

        int[] validAges = {25, 50};

        for (int age : validAges) {
            Customer customer = new Customer("01", age, CustomerTier.SILVER, 100, false);
            assertEquals(age, customer.getAge());
        }

        try {
            new Customer("01", 150, CustomerTier.SILVER, 100, false);
            fail("Expected IllegalArgumentException for age = 150");

        } catch (IllegalArgumentException e) {
            // expected
        }
    }

    // EQ Testing: Tests negative, zero, and positive loyalty point values.
    // Verifies that negative points are reset to 0, zero remains 0,
    // and positive points are preserved.

    @Test
    public void testLoyaltyPoints() {

        int[] inputs = {-50, 0, 100};
        int[] expected = {0, 0, 100};

        for (int i = 0; i < inputs.length; i++) {
            Customer customer = new Customer("01", 25, CustomerTier.GOLD, inputs[i], false);
            assertEquals("Failed for loyaltyPoints = " + inputs[i], expected[i], customer.getLoyaltyPoints());
        }
    }

   //setter tests make sure that gold loyalty points are assigned to the right customer tier.
    @Test
    public void testSetters() {
        Customer customer = new Customer("01", 25, CustomerTier.BRONZE, 100, false);
        customer.setTier(CustomerTier.GOLD);
        assertEquals(CustomerTier.GOLD, customer.getTier());
        customer.setLoyaltyPoints(500);
        assertEquals(500, customer.getLoyaltyPoints());
    }
}


