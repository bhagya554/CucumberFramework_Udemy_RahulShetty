package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PageObjectManager {

    public LandingPage landingPage;
    public TopDealsPage topDealsPage;
    public CheckoutPage checkoutPage;
    public WebDriver driver;
    public WebDriverWait wait;

    public PageObjectManager(WebDriver driver,WebDriverWait wait){
        this.driver=driver;
        this.wait=wait;
    }
    public LandingPage getLandingPage() {
        landingPage = new LandingPage(driver,wait);
        return landingPage;
    }

    public  TopDealsPage getTopDealsPage() {
        topDealsPage = new TopDealsPage(driver,wait);
        return topDealsPage;
    }

    public CheckoutPage getCheckoutPage(){
        checkoutPage = new CheckoutPage(driver);
        return checkoutPage;
    }

}
