package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.Assert.assertEquals;

public class LoginSteps {
    private WebDriver driver;

    @Before
    public void initializeDriver() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        driver.get("http://uitestingplayground.com/sampleapp");
        System.out.println("Navigated to login page");
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        driver.findElement(By.name("UserName")).sendKeys(username);
        driver.findElement(By.name("Password")).sendKeys(password);
        System.out.println("Entered credentials: " + username);
    }

    @And("I click the login button")
    public void i_click_the_login_button() {
        driver.findElement(By.id("login")).click();
        System.out.println("Clicked login button");
    }

    @Then("I should see the welcome message {string}")
    public void i_should_see_the_welcome_message(String expectedMessage) {
        String actualMessage = driver.findElement(By.id("loginstatus")).getText();
        assertEquals(expectedMessage, actualMessage);
        System.out.println("Login successful!");
    }

    @Then("I should see the error message {string}")
    public void i_should_see_the_error_message(String expectedMessage) {
        String actualMessage = driver.findElement(By.id("loginstatus")).getText();
        assertEquals(expectedMessage, actualMessage);
        System.out.println("Login failed as expected!");
    }

    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
