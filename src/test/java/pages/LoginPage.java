package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;

    // Locators
    private String lenderTab = "//*[@id=\"root\"]/div/div/div[2]/div/div[2]/div/div/div[1]";
    private String username = "input[placeholder='User Name']";
    private String password = "input[placeholder='Password']";
    private String signInBtn = "button:has-text('Sign In')";

    public LoginPage(Page page) {
        this.page = page;
    }

    public void selectLender() {
        page.click(lenderTab);
    }

    public void enterUsername(String user) {
        page.fill(username, user);
    }

    public void enterPassword(String pass) {
        page.fill(password, pass);
    }

    public void clickSignIn() {
        page.click(signInBtn);
    }

    public void loginAsLender(String user, String pass) {
        selectLender();
        enterUsername(user);
        enterPassword(pass);
        clickSignIn();
    }
}
