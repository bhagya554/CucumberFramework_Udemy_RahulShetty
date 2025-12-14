package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.LandingPage;
import utility.TestContextSetup;

import java.time.Duration;

public class LandingPageStepDefinition  {

    TestContextSetup testContextSetup;
    LandingPage landingPage;
    public LandingPageStepDefinition(TestContextSetup testContextSetup){
        this.testContextSetup=testContextSetup;
        this.landingPage = testContextSetup.pageObjectManager.getLandingPage();
    }

    @Given("User is on Greenkart landing page")
    public void user_is_on_greenkart_landing_page() {
        Assert.assertEquals(landingPage.getTitle(),"GreenKart - veg and fruits kart");
    }
    @When("^User searches for product with short name (.+) and retrieves results$")
    public void user_searches_for_product_with_short_name_and_retrieves_results(String productShortName) throws InterruptedException {

        landingPage.searchItem(productShortName);
        Thread.sleep(2000);
       //WebElement landingPageProduct=testContextSetup.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h4[@class='product-name']")));
        testContextSetup.landingPageProductName=landingPage.getProductName().split("-")[0].trim();
        System.out.println(testContextSetup.landingPageProductName + " is retrived from landing page");
        Assert.assertTrue(testContextSetup.landingPageProductName.contains(productShortName),"Searched product not retrieved");
    }


    @When("User adds {int} items to the cart")
    public void userAddsItemsToTheCart(int count) throws InterruptedException {
        //landingPage=testContextSetup.pageObjectManager.getLandingPage();
        landingPage.clickAddButton(count);
        landingPage.clickAddToCart();
    }

    @And("Proceeds to checkout")
    public void proceedsToCheckout() {
        landingPage.clickOnCartIcon();
        landingPage.clickOnProceedToCheckout();
    }


}
