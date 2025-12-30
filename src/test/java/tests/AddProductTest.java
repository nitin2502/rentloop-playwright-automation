package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.AddProductPage;

public class AddProductTest extends BaseTest {

    @Test
    public void addProductSuccessfully() {

        AddProductPage addProduct = new AddProductPage(page);
        page.navigate("https://rentloop.shauryatechnosoft.com/add-product/0");
        addProduct.enterProductName("Professional Power Drill");
        addProduct.selectCategory("Travels");
        addProduct.enterRentPerDay("500");
        addProduct.enterSecurityDeposit("2000");
        addProduct.enterPickupAddress("Pune, Maharashtra");
        addProduct.enterDescription("Heavy duty drill with accessories");

        addProduct.submitForm();
    }
}
