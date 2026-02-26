package stepdefinitions;

import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.DriverFactory;

import java.util.List;
import java.util.Map;

public class LoginSteps {

    WebDriver driver;

    // ================= COMMON STEPS =================

    @Given("user launches browser")
    public void user_launches_browser() {
        driver = DriverFactory.getDriver();
    }

    @When("user opens login page")
    public void user_opens_login_page() {
        driver.get("https://practicetestautomation.com/practice-test-login/");
    }

    // ================= HELPER METHOD =================

    private void performLogin(String username, String password) {

        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(username);

        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(password);

        driver.findElement(By.id("submit")).click();

        String url = driver.getCurrentUrl();

        if (url.contains("logged-in-successfully")) {
            System.out.println("PASS for: " + username);
            driver.navigate().back();
        } else {
            System.out.println("FAIL for: " + username);
        }
    }

    // ================= USE CASE 1: DATA TABLE =================

    @When("user enters following credentials")
    public void user_enters_following_credentials(DataTable dataTable) {

        List<Map<String, String>> users =
                dataTable.asMaps(String.class, String.class);

        for (Map<String, String> user : users) {
            performLogin(user.get("username"), user.get("password"));
        }
    }

    @Then("user validates login results")
    public void user_validates_login_results() {
        DriverFactory.quitDriver();
    }

    // ================= USE CASE 2: TRUE LIST =================

    @When("user enters usernames")
    public void user_enters_usernames(DataTable dataTable) {

        List<String> usernames = dataTable.asList();

        for (String username : usernames) {

            // List has no password → use fixed one
            performLogin(username, "Password123");
        }
    }

    @Then("close browser")
    public void close_browser() {
        DriverFactory.quitDriver();
    }
    
 // ================= MYSQL DATA DRIVEN =================

    @When("user logs in using database data")
    public void user_logs_in_using_database_data() {

        List<String[]> users = utils.DBUtils.getLoginData();

        for (String[] user : users) {

            String username = user[0];
            String password = user[1];

            System.out.println("DB Login: " + username);

            performLogin(username, password);
        }
    }
}