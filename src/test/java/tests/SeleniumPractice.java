package tests;

import base.BasePage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.DriverManager;

import java.time.Duration;

public class SeleniumPractice extends BasePage {


    By state=By.id("state");
    By city=By.id("city");

    By alert1=By.xpath("(//*[@type='button' and @class='btn btn-primary'])[1]");
    By alert2=By.xpath("(//*[@type='button' and @class='btn btn-primary'])[2]");
    By alert3=By.xpath("(//*[@type='button' and @class='btn btn-primary'])[3]");
    By alert4=By.xpath("(//*[@type='button' and @class='btn btn-primary'])[4]");

    @BeforeMethod
    public void setup(){
        DriverManager.setDriver(new ChromeDriver());
    }

    @Test
    public void validateDropDown() {
        openURL("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        WebElement stateElement=getElement(state);
        scrollToElement(stateElement);
        Select stateSelector =new Select(stateElement);
        stateSelector.selectByIndex(1);
    }

    @Test
    public void validateAlerts()
    {
        openURL("https://www.tutorialspoint.com/selenium/practice/alerts.php");
        getElement(alert4).click();

        Alert alert=new WebDriverWait(getDriver(), Duration.ofSeconds(10)).until(ExpectedConditions.alertIsPresent());
        getDriver().switchTo().alert();
        System.out.println(alert.getText());
        alert.sendKeys("sachin");
        System.out.println(alert.getText());
        alert.accept();

    }

    @Test
    public void validateIframe()
    {

        By iframe1=By.xpath("//iframe[1]");
        By iFrameText= By.xpath("//h1[@class='mb-3 fw-normal border-bottom text-left pb-2 mb-4']");
        openURL("https://www.tutorialspoint.com/selenium/practice/frames.php");

        WebElement iFrameEle= getElement(iframe1);
        getDriver().switchTo().frame(iFrameEle);


        System.out.println(getElement(iFrameText).getText());


    }



    @AfterMethod
    public void tearDown(){
        getDriver().quit();
        DriverManager.unload();
    }
}
