package StepDefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.cucumber.java.en.*;
import static org.junit.Assert.assertTrue;
import hooks.Hooks;

public class AmazonSteps {

    // ------------------- Home Page Steps -------------------
    @Given("the user opens a web browser")
    public void open_web_browser() {
        // Browser initialized in Hooks.java
    }

    @When("the user navigates to {string}")
    public void navigate_to(String url) {
        Hooks.driver.get(url);
    }

    @Then("the Amazon home page should be displayed")
    public void amazon_home_page_displayed() {
        Hooks.wait.until(ExpectedConditions.titleContains("Amazon"));
        String title = Hooks.driver.getTitle();
        System.out.println("Amazon home page title: " + title);
        assertTrue("Amazon home page title check", title.toLowerCase().contains("amazon"));
    }

    @Then("the page title should contain {string}")
    public void page_title_should_contain(String text) {
        Hooks.wait.until(ExpectedConditions.titleContains(text));
        String title = Hooks.driver.getTitle();
        System.out.println("Page title: " + title);
        assertTrue("Page title contains check", title.toLowerCase().contains(text.toLowerCase()));
    }

    @Then("the Amazon logo should be visible")
    public void amazon_logo_visible() {
        WebElement logo = Hooks.wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("nav-logo-sprites"))
        );
        assertTrue("Amazon logo visibility check", logo.isDisplayed());
    }

    @Given("the user is on the Amazon home page")
    public void user_on_amazon_home_page() {
        Hooks.driver.get("https://www.amazon.com");
        Hooks.wait.until(ExpectedConditions.titleContains("Amazon"));
    }

    // ------------------- Sign-in Page Steps -------------------
    @When("the user clicks on the {string} button")
    public void the_user_clicks_on_the_button(String buttonName) {
        if (buttonName.equalsIgnoreCase("Sign In")) {
            WebElement signInButton = Hooks.wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("nav-link-accountList"))
            );
            signInButton.click(); // Navigate by clicking, not URL
        } else {
            throw new IllegalArgumentException("Button '" + buttonName + "' not recognized");
        }
    }

    @Then("the sign-in page should be displayed")
    public void signin_page_displayed() {
        Hooks.wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("ap_email_login"))
        );
        String title = Hooks.driver.getTitle();
        System.out.println("Sign-in page title: " + title);
        assertTrue("Sign-in page title check", title.toLowerCase().contains("sign-in"));
    }

    @Given("the user is on the Amazon sign-in page")
    public void user_on_signin_page() {
        // Navigate via home page
        Hooks.driver.get("https://www.amazon.com");
        WebElement signInButton = Hooks.wait.until(
                ExpectedConditions.elementToBeClickable(By.id("nav-link-accountList"))
        );
        signInButton.click();
        Hooks.wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("ap_email_login"))
        );
    }

    // ------------------- Login Steps -------------------
    @When("the user enters a valid username {string}")
    public void enter_username(String username) {
        WebElement emailField = Hooks.wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("ap_email_login"))
        );
        emailField.clear();
        emailField.sendKeys(username);

        WebElement continueButton = Hooks.wait.until(
                ExpectedConditions.elementToBeClickable(By.id("continue"))
        );
        continueButton.click();
    }

    @When("the user enters a valid password {string}")
    public void enter_password(String password) {
        WebElement passwordField = Hooks.wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("ap_password"))
        );
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    @When("the user clicks the {string} button")
    public void clicks_sign_in_button(String buttonName) {
        if (buttonName.equalsIgnoreCase("Sign In")) {
            WebElement signInSubmit = Hooks.wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("signInSubmit"))
            );
            signInSubmit.click();
        } else {
            throw new IllegalArgumentException("Button '" + buttonName + "' not recognized");
        }
    }

    @Then("the user should be successfully logged in")
    public void user_logged_in() {
        WebElement accountList = Hooks.wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("nav-link-accountList"))
        );
        String accountText = accountList.getText();
        System.out.println("Account text: " + accountText);
        assertTrue("User login verification", accountText.toLowerCase().contains("hello"));
    }

    @Then("the Amazon account home page should be displayed")
    public void amazon_account_home_page_displayed() {
        String currentUrl = Hooks.driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);
        assertTrue("Account home page URL check", currentUrl.contains("https://www.amazon.com/"));
    }
}
