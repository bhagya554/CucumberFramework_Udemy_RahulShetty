package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import pages.LandingPage;
import pages.PageObjectManager;
import pages.TopDealsPage;
import utility.TestContextSetup;

import java.util.Set;

public class TopDealsPageStepDefinition {

    public String offerPageProductName;
    TestContextSetup testContextSetup;
    TopDealsPage topDealsPage;
    LandingPage landingPage;
    public TopDealsPageStepDefinition(TestContextSetup testContextSetup){
        this.testContextSetup=testContextSetup;
        this.topDealsPage= testContextSetup.pageObjectManager.getTopDealsPage();
        this.landingPage = testContextSetup.pageObjectManager.getLandingPage();
    }

    @Then("^User searches for product with same short name (.+) in offers page$")
    public void user_searches_for_procuct_with_same_short_name_in_offers_page_and_verify_the_presence(String shortName) {
        switchToWindow();
        topDealsPage.searchItem(shortName);
        //testContextSetup.wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-field"))).sendKeys(shortName);
        //WebElement offerPageProduct = testContextSetup.wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//table[@class='table table-bordered']/tbody/tr/td[1]")));
        offerPageProductName = topDealsPage.getProductName();
        System.out.println(offerPageProductName + " is retrieved from offers page");
        Assert.assertTrue(offerPageProductName.contains(shortName), "Searched product not retrieved");

    }

    public void switchToWindow(){
        landingPage.clickOnTopDeals();
        testContextSetup.genericUtils.switchWindowToChild();
    }
    @And("verify the landingPageProductName and OfferPage product name matches")
    public void verifyTheLandingPageProductNameAndOfferPageProductNameMatches() {
        Assert.assertEquals(testContextSetup.landingPageProductName, offerPageProductName);
    }
}


