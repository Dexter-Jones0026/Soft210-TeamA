import org.example.*;
import org.junit.Assert;
import org.junit.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;
public class ShippingService_Test {
    DiscountService discountService = new DiscountService();
    ShippingService shippingService = new ShippingService();

    OrderProcessor orderProcessor = new OrderProcessor(discountService, shippingService);
    Customer customer = new Customer("01",25, CustomerTier.SILVER,0,false);
    Order order = new Order("01",customer,"DOMESTIC");
    Order order2 = new Order("02",customer,"REGIONAL");
    Order order3 = new Order("03",customer,"INTERNATIONAL");
    Order order4 = new Order("04",customer,"NATIONAL");
    Item item = new Item("01","ELECTRONICS",10.0,false);


    @Test
    public void ShippingDomestic() throws Exception {
        double shippingCost = shippingService.calculateShippingCost(order, 50);
        Assert.assertEquals(10.0, shippingCost, 0.001);
    }

    @Test
    public void ShippingRegional() throws Exception {
        double shippingCost = shippingService.calculateShippingCost(order2, 50);
        Assert.assertEquals(25.0, shippingCost, 0.001);
    }

    @Test
    public void ShippingInternational() throws Exception {
        double shippingCost = shippingService.calculateShippingCost(order3, 50);
        Assert.assertEquals(50.0, shippingCost, 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void ShippingException() throws Exception {
        double shippingCost = shippingService.calculateShippingCost(order4, 100);
    }

    @Test
    public void ShippingDomesticSmallOrder() throws Exception {
        double shippingCost = shippingService.calculateShippingCost(order, 40);
        Assert.assertEquals(15.0, shippingCost, 0.001);
    }

    @Test
    public void ShippingRegionalSmallOrder() throws Exception {
        double shippingCost = shippingService.calculateShippingCost(order2, 40);
        Assert.assertEquals(30.0, shippingCost, 0.001);
    }

    @Test
    public void ShippingInternationalSmallOrder() throws Exception {
        double shippingCost = shippingService.calculateShippingCost(order3, 40);
        Assert.assertEquals(55.0, shippingCost, 0.001);
    }


    @Test
    public void testFreeDomesticShipping() {
        Order mockedOrder = Mockito.mock(Order.class);

        Mockito.when(mockedOrder.getShippingZone()).thenReturn("DOMESTIC");
        Mockito.when(mockedOrder.getExpressFee()).thenReturn(5.0);

        Assert.assertEquals(5.0,
                shippingService.calculateShippingCost(mockedOrder, 150.0), 0.001);

    }

    @Test
    public void testFreeDomesticShippingSpy() {
        Order spyOrder = Mockito.spy(order);

        Mockito.when(spyOrder.getShippingZone()).thenReturn("DOMESTIC");
        Mockito.when(spyOrder.getExpressFee()).thenReturn(5.0);

        Assert.assertEquals(5.0,
                shippingService.calculateShippingCost(spyOrder, 150.0), 0.001);
    }
}
