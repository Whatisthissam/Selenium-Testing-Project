
package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class AutomationTests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );

        driver.get("https://www.saucedemo.com/");
    }

    // Common login method
    public void login() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("user-name")
        )).sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_list")
        ));
    }

    // TEST CASE 1: Successful Login
    @Test
    public void verifySuccessfulLogin() {

        login();

        assertTrue(driver.getCurrentUrl().contains("inventory.html"));

        assertTrue(driver.findElement(
                By.className("inventory_list")
        ).isDisplayed());

        System.out.println("TC01: Login test passed!");
    }

    // TEST CASE 2: Product Sorting
    @Test
    public void verifyProductSorting() {

        login();

        WebElement sortDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.className("product_sort_container")
                )
        );

        Select sort = new Select(sortDropdown);
        sort.selectByValue("lohi");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_list")
        ));

        String firstPrice = driver.findElement(
                By.className("inventory_item_price")
        ).getText();

        assertEquals("$7.99", firstPrice);

        System.out.println("TC02: Product sorting test passed!");
    }

    // TEST CASE 3: Add Product to Cart

    @Test
    public void verifyAddToCart() {

        login();

        WebElement addButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("add-to-cart-sauce-labs-backpack")
                )
        );

        addButton.click();

        // Verify button changes to Remove
        WebElement removeButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("remove-sauce-labs-backpack")
                )
        );

        assertTrue(removeButton.isDisplayed());

        // Verify cart badge
        WebElement cartBadge = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector(".shopping_cart_badge")
                )
        );

        assertEquals("1", cartBadge.getText());

        System.out.println("TC03: Add to cart test passed!");
    }


    // TEST CASE 4: Product Search
    @Test
    public void verifyProductSearch() {

        // Open product search website
        driver.get("https://automationexercise.com/products");

        // ID Locator: Find search box
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("search_product")
                )
        );

        searchBox.sendKeys("Top");

        // CSS Selector: Find search button
        WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("#submit_search")
                )
        );

        searchButton.click();

        // XPath Locator: Verify search results heading
        WebElement searchHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(text(),'Searched Products')]")
                )
        );

        assertTrue(searchHeading.isDisplayed());

        System.out.println("TC04: Product search test passed!");
    }



    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
