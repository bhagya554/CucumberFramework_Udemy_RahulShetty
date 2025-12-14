package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.CheckoutPage;
import pages.LandingPage;
import utility.TestContextSetup;

public class CheckoutPageStepDefinition {
    TestContextSetup testContextSetup;
    CheckoutPage checkoutPage;
    public CheckoutPageStepDefinition(TestContextSetup testContextSetup)
    {
        this.testContextSetup=testContextSetup;
        this.checkoutPage = testContextSetup.pageObjectManager.getCheckoutPage();
    }


    @Then("Verify the correct item is displayed in checkout page i.e {string}")
    public void verifyTheCorrectItemIsDisplayedIE(String expectedItemName) {
            Assert.assertEquals(expectedItemName, checkoutPage.getProductName());
    }

    @And("Promo code Apply button is displayed")
    public void applyButtonIsDisplayed() {
        Assert.assertTrue(checkoutPage.isApplyButtonDisplayed());
    }


    @And("Place Order Button is displayed")
    public void placeOrderButtonIsDisplayed() {
        Assert.assertTrue(checkoutPage.isPlaceOrderButtonDisplayed());
    }
}
