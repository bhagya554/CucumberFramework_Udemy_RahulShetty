package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LandingPage {
    WebDriver driver;
    WebDriverWait wait;
    public LandingPage(WebDriver driver,WebDriverWait wait){
        this.driver=driver;
        this.wait=wait;
    }
    public By search= By.xpath("//input[@placeholder='Search for Vegetables and Fruits']");
    public By productName=By.xpath("//h4[@class='product-name']");

    public void searchItem(String name){
        driver.findElement(search).sendKeys(name);
    }

    public String getProductName(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
    }
    public void clickOnTopDeals(){
        driver.findElement(By.linkText("Top Deals")).click();
    }

    public By plusButton=By.linkText("+");
    public By addToCart=By.xpath("//button[text()='ADD TO CART']");
    public By cartIcon=By.xpath("//a[@class='cart-icon']");
    public By proceedToCheckout=By.xpath("//button[text()='PROCEED TO CHECKOUT']");
    public void clickAddButton(int n) throws InterruptedException {
        for(int i=0;i<n;i++){
            driver.findElement(plusButton).click();
            Thread.sleep(1000);
        }
    }

    public void clickAddToCart() throws InterruptedException {
        driver.findElement(addToCart).click();
        Thread.sleep(1000);
    }

    public void clickOnCartIcon(){
        driver.findElement(cartIcon).click();
    }

    public void clickOnProceedToCheckout(){
        driver.findElement(proceedToCheckout).click();
    }

    public String getTitle(){
        return driver.getTitle();
    }



}
