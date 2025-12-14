package utility;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.PageObjectManager;

import java.io.IOException;

public class TestContextSetup {

    public WebDriver driver;
    public WebDriverWait wait;
    public String landingPageProductName;
    public PageObjectManager pageObjectManager;
    public TestBase testBase;
    public GenericUtils genericUtils;
    public TestContextSetup() throws IOException {
        testBase=new TestBase();
        pageObjectManager=new PageObjectManager(testBase.webDriverManager(),testBase.wait);
        genericUtils = new GenericUtils(testBase.webDriverManager());
    }


}
