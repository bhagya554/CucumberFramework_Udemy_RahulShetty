package stepDefinitions;

import com.aventstack.extentreports.reporter.FileUtil;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import utility.TestContextSetup;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Hooks {
    TestContextSetup testContextSetup;

    public Hooks(TestContextSetup testContextSetup){
        this.testContextSetup = testContextSetup;
    }



    @After
    public void tearDown() throws IOException {
        testContextSetup.testBase.webDriverManager().quit();
    }

    @AfterStep
    public void takeScreenshot(Scenario scenario) throws IOException {
        WebDriver driver = testContextSetup.testBase.webDriverManager();
        if(scenario.isFailed()){
            File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
            byte[] byteFile = FileUtils.readFileToByteArray(src);
            scenario.attach(byteFile,"image/png","hello");
        }


    }

}
