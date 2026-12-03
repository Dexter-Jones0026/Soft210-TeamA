import junit.framework.Assert;
import org.example.*;
import org.junit.Test;

public class DiscountService_Test {

    DiscountService discountService = new DiscountService();


    // BVA Testing: Tests immediately below, at, and above
    // the 100 loyalty point boundary.
    @Test
    public void testLoyaltyPointsBelow100() {
        Customer customer = new Customer("01", 25, CustomerTier.REGULAR, 99, false);
        Order order = new Order("O1", customer, "DOMESTIC");
        Assert.assertEquals(0.00, discountService.calculateDiscountPercentage(order, 100.00), 0.001);
    }

    @Test
    public void testLoyaltyPointsAt100() {
        Customer customer = new Customer("01", 25, CustomerTier.REGULAR, 100, false);
        Order order = new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.05, discountService.calculateDiscountPercentage(order, 100.00), 0.001);
    }

    @Test
    public void testLoyaltyPointsAbove100() {
        Customer customer = new Customer("01", 25, CustomerTier.REGULAR, 101, false);
        Order order = new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.05, discountService.calculateDiscountPercentage(order, 100.00), 0.001);
    }

    // BVA Testing: Tests immediately below, at, and above
    // the 500 loyalty point boundary.
    @Test
    public void testLoyaltyPointsBelow500() {
        Customer customer = new Customer("01", 25, CustomerTier.REGULAR, 499, false);
        Order order = new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.05, discountService.calculateDiscountPercentage(order, 100.00), 0.001);
    }

    @Test
    public void testLoyaltyPointsAt500() {
        Customer customer = new Customer("01", 25, CustomerTier.REGULAR, 500, false);
        Order order = new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.10, discountService.calculateDiscountPercentage(order, 100.00), 0.001);
    }

    @Test
    public void testLoyaltyPointsAbove500() {
        Customer customer = new Customer("01", 25, CustomerTier.REGULAR, 501, false);
        Order order = new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.10, discountService.calculateDiscountPercentage(order, 100.00), 0.001);
    }

    // BVA Testing: Tests immediately below, at, and above
    // the 1000 loyalty point boundary.
    @Test
    public void testLoyaltyPointsBelow1000() {
        Customer customer = new Customer("01", 25, CustomerTier.REGULAR, 999, false);
        Order order = new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.10, discountService.calculateDiscountPercentage(order, 100.00), 0.001);
    }

    @Test
    public void testLoyaltyPointsAt1000() {
        Customer customer = new Customer("01", 25, CustomerTier.REGULAR, 1000, false);
        Order order = new Order("O1", customer, "DOMESTIC");
        Assert.assertEquals(0.15, discountService.calculateDiscountPercentage(order, 100.00), 0.001);
    }

    @Test
    public void testLoyaltyPointsAbove1000() {
        Customer customer = new Customer("01", 25, CustomerTier.REGULAR, 1001, false);
        Order order = new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.15, discountService.calculateDiscountPercentage(order, 100.00), 0.001);
    }

    // EQ Testing: Tests each customer tier to verify
// the correct tier discount is applied.

    @Test
    public void testRegularTier() {
        Customer c = new Customer("C1", 25, CustomerTier.REGULAR, 0, false);
        Order o = new Order("O1", c, "DOMESTIC");

        Assert.assertEquals(0.00,
                discountService.calculateDiscountPercentage(o, 100.00), 0.001);
    }

    @Test
    public void testSilverTier() {
        Customer customer = new Customer("01", 25, CustomerTier.SILVER, 0, false);
        Order order = new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.00, discountService.calculateDiscountPercentage(order, 100.00), 0.001);
    }

    @Test
    public void testGoldTier() {
        Customer customer= new Customer("01", 25, CustomerTier.GOLD, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.05, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }

    @Test
    public void testPlatinumTier() {
        Customer customer = new Customer("01", 25, CustomerTier.PLATINUM, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.10, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }

    // BVA Testing: Tests ages immediately below, at, and above
    // the 65-year-old senior discount boundary.

    @Test
    public void testSeniorDiscountBelow65() {
        Customer customer= new Customer("01", 64, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.00, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }

    @Test
    public void testSeniorDiscountAt65() {
        Customer customer= new Customer("01", 65, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.08, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }

    @Test
    public void testSeniorDiscountAbove65() {
        Customer customer= new Customer("01", 66, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.08, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }

    // BVA Testing: Tests ages immediately below, at, and above
    // the age 18 student discount boundary.

    @Test
    public void testStudentDiscountBelow18() {
        Customer customer= new Customer("01", 17, CustomerTier.REGULAR, 0, true);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.05, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }

    @Test
    public void testStudentDiscountAt18() {
        Customer customer= new Customer("01", 18, CustomerTier.REGULAR, 0, true);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.00, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }

    @Test
    public void testStudentDiscountAbove18() {
        Customer customer= new Customer("01", 19, CustomerTier.REGULAR, 0, true);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.00, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }

    // BVA Testing: Tests immediately below, at, and above
    // the $200 subtotal discount boundary.

    @Test
    public void testSubtotalBelow200() {
        Customer customer= new Customer("01", 25, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.00, discountService.calculateDiscountPercentage( order, 199.99), 0.001);
    }

    @Test
    public void testSubtotalAt200() {
        Customer customer= new Customer("01", 25, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.03, discountService.calculateDiscountPercentage( order, 200.00), 0.001);
    }

    @Test
    public void testSubtotalAbove200() {
        Customer customer= new Customer("01", 25, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.03, discountService.calculateDiscountPercentage( order, 200.01), 0.001);
    }

    // BVA Testing: Tests immediately below, at, and above
    // the $500 subtotal discount boundary.

    @Test
    public void testSubtotalBelow500() {
        Customer customer= new Customer("01", 25, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.03, discountService.calculateDiscountPercentage( order, 499.99), 0.001);
    }

    @Test
    public void testSubtotalAt500() {
        Customer customer= new Customer("01", 25, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.07, discountService.calculateDiscountPercentage( order, 500.00), 0.001);
    }

    @Test
    public void testSubtotalAbove500() {
        Customer customer= new Customer("01", 25, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");

        Assert.assertEquals(0.07, discountService.calculateDiscountPercentage( order, 500.01), 0.001);
    }

    // BVA Testing: Tests quantities immediately below, at, and above
    // the 20-item bulk discount boundary.

    @Test
    public void testBulkItemBelow20() {
        Customer customer= new Customer("01", 25, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");
        Item item = new Item("I1", "ELECTRONICS", 10.00, false);

        order.addItem(item, 19);
        Assert.assertEquals(0.00, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }

    @Test
    public void testBulkItemAt20() {
        Customer customer= new Customer("01", 25, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");
        Item item = new Item("I1", "ELECTRONICS", 10.00, false);

        order.addItem(item, 20);
        Assert.assertEquals(0.05, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }

    @Test
    public void testBulkItemAbove20() {
        Customer customer= new Customer("01", 25, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");
        Item item = new Item("I1", "ELECTRONICS", 10.00, false);

        order.addItem(item, 21);
        Assert.assertEquals(0.05, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }
    // EQ Testing: Verifies clearance items do not count
    // toward the 20-item bulk discount.

    @Test
    public void testClearanceItemsDoNotReceiveBulkDiscount() {
        Customer customer= new Customer("01", 25, CustomerTier.REGULAR, 0, false);
        Order order= new Order("O1", customer, "DOMESTIC");
        Item item = new Item("I1", "ELECTRONICS", 10.00, true);

        order.addItem(item, 20);

        Assert.assertEquals(0.00, discountService.calculateDiscountPercentage( order, 100.00), 0.001);
    }


    // BVA Testing: Verifies the global discount cap
    // prevents the total discount from exceeding 40%.

    @Test
    public void testMaximumDiscountCap() {
        Customer customer= new Customer("01", 65, CustomerTier.PLATINUM, 1000, false);
        Order order= new Order("O1", customer, "DOMESTIC");
        Item item = new Item("I1", "ELECTRONICS", 10.00, false);

        order.addItem(item, 20);

        Assert.assertEquals(0.40, discountService.calculateDiscountPercentage( order, 500.00), 0.001);
    }



}