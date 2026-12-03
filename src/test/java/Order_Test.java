import org.example.Customer;
import org.example.CustomerTier;
import org.example.Item;
import org.example.Order;
import org.junit.Assert;
import org.junit.Test;

public class Order_Test {

    Customer customer = new Customer("01",18, CustomerTier.SILVER,200,false);
    Order order1 = new Order("01",customer,"Regional");
    Item item = new Item("01","Electronics",15.0,false);

    @Test(expected = IllegalArgumentException.class)
    public void testQuantity0() {

        order1.addItem(item,0);
    }

    @Test
    public void testQuantity1() {
        order1.addItem(item,1);
        Assert.assertEquals(Integer.valueOf(1), order1.getItems().get(item));
    }
    @Test
    public void testQuantity25() {
        order1.addItem(item,25);
        Assert.assertEquals(Integer.valueOf(25), order1.getItems().get(item));
    }
    @Test
    public void testQuantity50() {
        order1.addItem(item,50);
        Assert.assertEquals(Integer.valueOf(50), order1.getItems().get(item));
    }
    @Test(expected = IllegalArgumentException.class)
    public void testQuantity51() {
        order1.addItem(item,51);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testQuantityNeg() {
        order1.addItem(item,-1);
    }
    @Test(expected = IllegalArgumentException.class)
    public void testQuantity100() {
        order1.addItem(item,100);
    }
}