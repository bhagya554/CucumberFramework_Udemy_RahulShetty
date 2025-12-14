package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    WebDriver driver;
    public CheckoutPage(WebDriver driver){
        this.driver=driver;
    }
    By product = By.className("product-name");
    By apply = By.xpath("//button[text()='Apply']");
    By placeOrder = By.xpath("//button[text()='Place Order']");
    public String getProductName(){
       String productName= driver.findElement(product).getText().split("-")[0].trim();
        System.out.println(productName + " extracted from checkout page ");
       return productName;
    }

    public boolean isApplyButtonDisplayed(){
        return driver.findElement(apply).isDisplayed();
    }

    public boolean isPlaceOrderButtonDisplayed(){
        return driver.findElement(placeOrder).isDisplayed();
    }

}
