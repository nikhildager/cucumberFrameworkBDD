package StepDefinition;

import org.testng.Assert;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import PageObject.AddNewCustomerPage;
import PageObject.LoginPage;
import PageObject.SearchCustomerPage;
import Utitlities.ReadConfig;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

/* Child class of BaseClass */
public class StepDef extends BaseClass {

    @Before
    public void setup() {
        readConfig = new ReadConfig();
        log = LogManager.getLogger("StepDef");

        System.out.println("Setup method executed..");

        String browser = readConfig.getBrowser();

        // Launch browser
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;

            case "msedge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;

            default:
                driver = null;
                break;
        }

        log.info("Browser setup completed.");
    }

    @Given("User Launch Chrome browser")
    public void user_launch_chrome_browser() {
        loginPg = new LoginPage(driver);
        addNewCustPg = new AddNewCustomerPage(driver);
        SearchCustPg = new SearchCustomerPage(driver);
        log.info("Browser initialized and page objects created.");
    }

    @When("User opens URL {string}")
    public void user_opens_url(String url) {
        driver.get(url);
        log.info("Navigated to URL: " + url);
    }

    @When("User enters Email as {string} and Password as {string}")
    public void user_enters_email_as_and_password_as(String emailadd, String password) {
        loginPg.enterEmail(emailadd);
        loginPg.enterPassword(password);
        log.info("Entered email and password.");
    }

    @When("Click on Login")
    public void click_on_login() {
        loginPg.clickOnLoginButton();
        log.info("Clicked on login button.");
    }

    // Login Feature
    @Then("Page Title should be {string}")
    public void page_title_should_be(String expectedTitle) {
        log.info("Verifying page title...");
        Assert.assertEquals(driver.getTitle(), expectedTitle, "Login feature - Page title mismatch!");
        log.info("Page title matched successfully.");
    }

    @When("User click on Log out link")
    public void user_click_on_log_out_link() {
        loginPg.clickOnLogOutButton();
        log.info("Clicked on logout link.");
    }

    // Add New Customer Feature
    @Then("User can view Dashboad")
    public void user_can_view_dashboad() {
        String expectedTitle = "Dashboard / nopCommerce administration";
        String actualTitle = addNewCustPg.getPageTitle();
        log.info("Verifying dashboard page title...");
        Assert.assertEquals(actualTitle, expectedTitle, "Dashboard page title mismatch!");
        log.info("Dashboard page title matched successfully.");
    }

    @When("User click on customers Menu")
    public void user_click_on_customers_menu() {
        addNewCustPg.clickOnCustomersMenu();
        log.info("Clicked on Customers menu.");
        sleep(2000);
    }

    @When("click on customers Menu Item")
    public void click_on_customers_menu_item() {
        addNewCustPg.clickOnCustomersMenuItem();
        log.info("Clicked on Customers menu item.");
        sleep(2000);
    }

    @When("click on Add new button")
    public void click_on_add_new_button() {
        addNewCustPg.clickOnAddnew();
        log.info("Clicked on Add New button.");
    }

    @Then("User can view Add new customer page")
    public void user_can_view_add_new_customer_page() {
        String expectedTitle = "Add a new customer / nopCommerce administration";
        String actualTitle = addNewCustPg.getPageTitle();
        log.info("Verifying Add New Customer page title...");
        Assert.assertEquals(actualTitle, expectedTitle, "Add New Customer page title mismatch!");
        log.info("Add New Customer page title matched successfully.");
    }

    @When("User enter customer info")
    public void user_enter_customer_info() {
        addNewCustPg.enterEmail(generateEmailId() + "@gmail.com");
        addNewCustPg.enterPassword("test1");
        addNewCustPg.enterFirstName("Prachi");
        addNewCustPg.enterLastName("Gupta");
        addNewCustPg.enterGender("Female");
        addNewCustPg.enterDob("6/13/1988");
        addNewCustPg.enterCompanyName("CodeStudio");
        addNewCustPg.enterAdminContent("Admin content");
        addNewCustPg.enterManagerOfVendor("Vendor 1");

        log.info("Customer information entered.");
    }

    @When("click on Save button")
    public void click_on_save_button() {
        addNewCustPg.clickOnSave();
        log.info("Clicked on Save button.");
    }

    @Then("User can view confirmation message {string}")
    public void user_can_view_confirmation_message(String expectedConfirmationMsg) {
        String bodyTagText = driver.findElement(By.tagName("body")).getText();
        log.info("Verifying confirmation message: " + expectedConfirmationMsg);
        Assert.assertTrue(bodyTagText.contains(expectedConfirmationMsg),
                "Expected confirmation message not found! Actual text: " + bodyTagText);
        log.info("Confirmation message verified successfully.");
    }

    // Search Customer by Email
    @When("Enter customer EMail")
    public void enter_customer_e_mail() {
        SearchCustPg.enterEmailAdd("victoria_victoria@nopCommerce.com");
        log.info("Email address entered.");
    }

    @When("Click on search button")
    public void click_on_search_button() {
        SearchCustPg.clickOnSearchButton();
        log.info("Clicked on search button.");
        sleep(2000);
    }

    @Then("User should found Email in the Search table")
    public void user_should_found_email_in_the_search_table() {
        String expectedEmail = "victoria_victoria@nopCommerce.com";
        log.info("Verifying email exists in the search table: " + expectedEmail);
        Assert.assertTrue(SearchCustPg.searchCustomerByEmail(expectedEmail),
                "Expected email not found in the search table: " + expectedEmail);
        log.info("Email found in the search table successfully.");
    }

    // Search Customer by Name
    @When("Enter customer FirstName")
    public void enter_customer_first_name() {
        SearchCustPg.enterFirstName("Victoria");
    }

    @When("Enter customer LastName")
    public void enter_customer_last_name() {
        SearchCustPg.enterLastName("Terces");
    }

    @Then("User should found Name in the Search table")
    public void user_should_found_name_in_the_search_table() {
        String expectedName = "Victoria Terces";
        log.info("Verifying customer name exists in the search table: " + expectedName);
        Assert.assertTrue(SearchCustPg.searchCustomerByName(expectedName),
                "Expected customer name not found in the search table: " + expectedName);
        log.info("Customer name found in the search table successfully.");
    }

    // Tear Down
    @After
    public void teardown(Scenario sc) {
        if (driver != null && sc.isFailed()) {
            String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
            String fileWithPath = "C:\\Users\\DELL\\OneDrive\\Desktop\\demoMeven\\CucumberFramework\\Screenshot\\failedScreenshot_" + timestamp + ".png";

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(fileWithPath);
            try {
                FileUtils.copyFile(srcFile, destFile);
            } catch (IOException e) {
                e.printStackTrace();
            }

            // Attach screenshot to Cucumber report
            try {
                final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                sc.attach(screenshot, "image/png", "Failed Scenario Screenshot");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        if (driver != null) {
            driver.quit();
            log.info("Browser closed.");
        }
    }

    // Helper method for sleep
    private void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}