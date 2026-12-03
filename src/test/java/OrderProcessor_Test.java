import org.example.*;
import org.junit.Assert;
import org.junit.Test;

public class OrderProcessor_Test {
    DiscountService discountService = new DiscountService();
    ShippingService shippingService = new ShippingService();

    OrderProcessor orderProcessor = new OrderProcessor(discountService, shippingService);
    Customer customer = new Customer("01",25,CustomerTier.SILVER,0,false);
    Order order = new Order("01",customer,"DOMESTIC");
    Item item = new Item("01","ELECTRONICS",10.0,false);
    Item item2 = new Item("02","GROCERY",10.0,false);


    //exception
    @Test(expected = OrderProcessingException.class)
    public void AlreadyProcessedOrder() throws OrderProcessingException {
        order.addItem(item,1);
        order.setProcessed(true);
        orderProcessor.processOrder(order);
    }
    //exception
    @Test(expected = OrderProcessingException.class)
    public void EmptyOrder() throws OrderProcessingException {
        orderProcessor.processOrder(order);
    }
    //data flow
    @Test
    public void SubtotalCalculation() throws OrderProcessingException {
        order.addItem(item, 1);
        double actual = orderProcessor.processOrder(order);

        Assert.assertEquals(25.80, actual, 0.001);
    }
    //data flow
    @Test
    public void DiscountCalculation() throws OrderProcessingException {
        order.addItem(item, 20);
        double actual = orderProcessor.processOrder(order);
        Assert.assertEquals(198.72, actual, 0.001);
    }
    // Data-Flow Testing: Verifies subtotal flows into the final total.
    @Test
    public void SubtotalAndFinalTotal() throws OrderProcessingException {
        Order testOrder = new Order("02", customer, "DOMESTIC");
        testOrder.addItem(item, 1);
        double result = orderProcessor.processOrder(testOrder);
        Assert.assertEquals(25.80, result, 0.001);
    }

    // Data-Flow Testing: Verifies discounted subtotal is used to calculate tax.
    @Test
    public void DiscountedSubtotalUsedForTax() throws OrderProcessingException {
        Order testOrder = new Order("04", customer, "DOMESTIC");
        testOrder.addItem(item, 20);
        orderProcessor.processOrder(testOrder);
        Assert.assertEquals(14.72, OrderProcessor.getTax(), 0.001);
    }
    // Data-Flow Testing: Verifies final total is used to calculate loyalty points.
    @Test
    public void FinalTotalUsedForLoyaltyPoints() throws OrderProcessingException {
        Order testOrder = new Order("05", customer, "DOMESTIC");
        testOrder.addItem(item, 1);

        int before = customer.getLoyaltyPoints();
        orderProcessor.processOrder(testOrder);
        Assert.assertEquals(before + 2, customer.getLoyaltyPoints());
    }
    //eq
    @Test
    public void GroceryTaxCalculation() throws OrderProcessingException {
        order.addItem(item2,1);
        orderProcessor.processOrder(order);
        Assert.assertEquals(0.0,OrderProcessor.getTax(),0.001);
    }
    //eq
    @Test
    public void ItemTaxCalculation() throws OrderProcessingException {
        order.addItem(item,1);
        orderProcessor.processOrder(order);
        Assert.assertEquals(0.8,OrderProcessor.getTax(),0.001);
    }

    // EQ Testing: Verifies that grocery items are tax-exempt
    // while electronics items are still taxed.
    @Test
    public void MixedGroceryAndElectronicsTax() throws OrderProcessingException {
        order.addItem(item, 1);
        order.addItem(item2, 1);
        orderProcessor.processOrder(order);
        Assert.assertEquals(0.8, OrderProcessor.getTax(), 0.001);
    }

    // State Testing: Verifies that an order is marked as processed
    // after successful processing.
    @Test
    public void OrderMarkedProcessed() throws OrderProcessingException {
        order.addItem(item, 1);
        orderProcessor.processOrder(order);
        Assert.assertTrue(order.isProcessed());
    }

}
