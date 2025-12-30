package base;

import com.microsoft.playwright.Page;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import pages.LoginPage;

public class BaseTest {

    protected Page page;

    @BeforeClass
    public void setUp() {
        page = PlaywrightFactory.initBrowser();

        // 🔹 Step 1: Navigate to Log in
        page.navigate("https://rentloop.shauryatechnosoft.com/sign-in");

        // 🔹 Step 2: Login
        LoginPage loginPage = new LoginPage(page);
        loginPage.loginAsLender(
                "lender_user",
                "password123"
        );

        // 🔹 Optional wait till dashboard loads
        page.waitForURL("**/dashboard");
    }

    @AfterClass
    public void tearDown() {
        PlaywrightFactory.closeBrowser();
    }
}
