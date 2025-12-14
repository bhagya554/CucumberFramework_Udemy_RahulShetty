package utility;

import org.openqa.selenium.WebDriver;
import pages.LandingPage;

import java.util.Set;

public class GenericUtils {
    public WebDriver driver;

    public GenericUtils(WebDriver driver){
        this.driver = driver;
    }

    public void switchWindowToChild(){

            String parent =driver.getWindowHandle();
            Set<String> allWindows = driver.getWindowHandles();
            for (String s : allWindows) {
                if (!(s.equals(parent))) {
                    driver.switchTo().window(s);
                }

        }
    }
}
