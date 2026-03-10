package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

import org.openqa.selenium.WebElement;
public class SearchPage {

    WebDriver driver;
    WebDriverWait wait;

    By searchBox = By.id("twotabsearchtextbox");
    By searchButton = By.id("nav-search-submit-button");
    By sortDropdown = By.id("s-result-sort-select");

    public SearchPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // enter product
    public void enterProduct(String product) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        driver.findElement(searchBox).sendKeys(product);
    }

    // click search
    public void clickSearch() {

        wait.until(ExpectedConditions.elementToBeClickable(searchButton));
        driver.findElement(searchButton).click();
    }

    // sort products
    public void sortProduct(String sortType) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown));

        Select sort = new Select(driver.findElement(sortDropdown));
        sort.selectByVisibleText(sortType);
    }

    // validate results
    public boolean verifyResults() {

        return driver.getTitle().contains("Amazon");
    }
    
    public boolean verifyPriceSorting() {

        List<WebElement> priceElements = driver.findElements(By.cssSelector(".a-price-whole"));

        List<Integer> actualPrices = new ArrayList<>();

        // Collect prices
        for (WebElement price : priceElements) {

            String priceText = price.getText().replace(",", "");

            int priceValue = Integer.parseInt(priceText);

            actualPrices.add(priceValue);
        }

        // Print prices from UI
        System.out.println("Prices displayed on UI:");
        System.out.println(actualPrices);

        // Create sorted list
        List<Integer> sortedPrices = new ArrayList<>(actualPrices);
        sortedPrices.sort(Collections.reverseOrder());

        // Print expected sorted prices
        System.out.println("Expected sorted prices (High to Low):");
        System.out.println(sortedPrices);

        boolean result = actualPrices.equals(sortedPrices);

        if(result) {
            System.out.println("PASS: Products are correctly sorted by Price High to Low");
        } else {
            System.out.println("FAIL: Products are NOT sorted correctly");
        }

        return result;
    }
    

}