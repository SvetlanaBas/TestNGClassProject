package Class67_to_71_TestNGClass1;

import org.testng.annotations.Test;

public class CartTest extends BaseTest{

    @Test
    public void verifyUserCanRemoveProduct() {
        System.out.println("6_Test verify User Can Remove Product");
    }

    @Test (groups = {"smoke", "shyam"})
    public void verifyUserCanClickOnCheckout() {
        System.out.println("7_Test verify User Can Click ON CheckOut");
    }

    @Test
    public void verifyUserCanClickOnContinueShopping() {
        System.out.println("8_Test verify User Can Click ON Continue Shopping");
    }
}
