package base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverManager;

import java.time.Duration;

public class BasePage {



    protected WebDriver getDriver()
    {
        return DriverManager.getDriver();

    }

    public void waitForPageLoad()
    {
        JavascriptExecutor js=(JavascriptExecutor) getDriver();
        WebDriverWait wait=new WebDriverWait(getDriver(), Duration.ofSeconds(5));
        wait.until(driver->
        js.executeScript("return document.readyState").equals("complete"));
    }

    public void openURL(String URL) {
        getDriver().get(URL);
        getDriver().manage().window().maximize();
        waitForPageLoad();
    }

    public WebElement getElement(By locator)
    {
        return getDriver().findElement(locator);
    }

    public void waitForDisplayed(WebElement element)
    {
        WebDriverWait wait=new WebDriverWait(getDriver(),Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void scrollToElement(WebElement element){
        ((JavascriptExecutor)getDriver()).executeScript("arguments[0].scrollIntoView(true)",element);
    }




}
