package stepDefinitions;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.LinkedlnPage;
import utilities.DriverFactory;

import java.util.Arrays;
import java.util.List;

public class LinkedlnTestsStepDefinitons {

    WebDriver driver = DriverFactory.getDriver();
    LinkedlnPage linkedlnPage = new LinkedlnPage(driver);
    String lastKeyword;

    @Given("Logged in to LinkedIn")
    public void loggedInToLinkedIn() {
        driver.get("https://www.linkedin.com/login");
        linkedlnPage.loggedInToLinkedIn();
    }

    @Given("Logged in to LinkedIn2")
    public void loggedInToLinkedIn2() {
        driver.get("https://www.linkedin.com/login");
        linkedlnPage.loggedInToLinkedIn();
    }

    @When("Create a new company page")
    public void createANewCompanyPage() {
        linkedlnPage.createANewCompanyPage();
    }

    @And("Post a message on the company page")
    public void postAMessageOnTheCompanyPage() {
        linkedlnPage.postAMessageOnTheCompanyPage();
    }

    @Then("delete the company page")
    public void deleteTheCompanyPage() {
        linkedlnPage.deleteTheCompanyPage();
    }

    @When("Search for multiple titles")
    public void searchForMultipleTitles() {
        List<String> titles = Arrays.asList(
                "Co-Founder", "CEO", "CTO", "COO", "CIO", "CMO", "Genel Müdür"
        );

        for(String title : titles){
            linkedlnPage.searchFor(title);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {}
        }

        linkedlnPage.saveAllResultsToPDF(titles);
    }


}
