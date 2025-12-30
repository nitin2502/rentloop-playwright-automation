package pages;

import com.microsoft.playwright.Page;

public class AddProductPage {

    private Page page;

    // Locators
    private String productName = "input[placeholder='e.g., Professional Power Drill Set']";
    private String category = "div:has-text('Select category')";
    private String rentPerDay = "input[placeholder='Rent Per Day']";
    private String securityDeposit = "input[placeholder='Security Deposit']";
    private String pickupAddress = "input[placeholder='Enter your pickup address']";
    private String description = "textarea";
    private String submitBtn = "button:has-text('Submit')";

    public AddProductPage(Page page) {
        this.page = page;
    }

    public void enterProductName(String name) {
        page.fill(productName, name);
    }

    public void selectCategory(String value) {
        page.click(category);
        page.click("text=" + value);
    }

    public void enterRentPerDay(String rent) {
        page.fill(rentPerDay, rent);
    }

    public void enterSecurityDeposit(String deposit) {
        page.fill(securityDeposit, deposit);
    }

    public void enterPickupAddress(String address) {
        page.fill(pickupAddress, address);
    }

    public void enterDescription(String desc) {
        page.fill(description, desc);
    }

    public void submitForm() {
        page.click(submitBtn);
    }
}
