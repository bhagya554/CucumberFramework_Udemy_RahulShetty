package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TopDealsPage {
    WebDriver driver;
    WebDriverWait wait;
    public TopDealsPage(WebDriver driver,WebDriverWait wait){
        this.driver=driver;
        this.wait=wait;
    }
    public By search= By.id("search-field");
    public By productName=By.xpath("//table[@class='table table-bordered']/tbody/tr/td[1]");

    public void searchItem(String name){
        wait.until(ExpectedConditions.visibilityOfElementLocated(search)).sendKeys(name);
    }

    public String getProductName(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)).getText();
    }
}
