package stepdefinitions;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

import org.testng.Assert;

public class LoginFunctionalitysteps {
    WebDriver driver;

    @Given("user  open counterclick Application")
    public void user_opens_the_click_counter_application() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://qaclickcounter.ccbp.tech/");
    }

    @When("user click the clickme button 5 times")
    public void user_clicks_on_the_click_me_button_5_times() {
        for (int i = 0; i < 5; i++) {
            driver.findElement(By.className("button")).click();
        }
    }

    @Then("counter value should be 5")
    public void counter_value_should_be_5() {
        String actualText = driver.findElement(By.className("counter-value")).getText();
        Assert.assertEquals(actualText, "5", "Counter value mismatch");
    }

    @And("user close the browser")
    public void user_closes_the_browser() {
        driver.quit();
    }
}
