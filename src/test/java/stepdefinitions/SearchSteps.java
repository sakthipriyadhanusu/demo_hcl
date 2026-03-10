package stepdefinitions;

import base.BaseClass;
import pages.SearchPage;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class SearchSteps extends BaseClass {

    SearchPage searchPage;

    @Given("User launches the Amazon website")
    public void launchWebsite() {

        setup();
        searchPage = new SearchPage(driver);
    }

    @When("User enters {string} in the search box")
    public void enterProduct(String product) {

        searchPage.enterProduct(product);
    }

    @And("User clicks the search button")
    public void clickSearch() {

        searchPage.clickSearch();
    }

    @And("User selects sort by {string}")
    public void sortProducts(String sortType) {

        searchPage.sortProduct(sortType);
    }

    @Then("Sorted product results should be displayed")
    public void validateResults() {

    	Assert.assertTrue(searchPage.verifyPriceSorting());

        System.out.println("Product search and sorting successful");

        tearDown();
    }
}