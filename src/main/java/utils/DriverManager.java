package utils;

import org.openqa.selenium.WebDriver;

public class DriverManager {

    private  static final ThreadLocal<WebDriver> driverStorage=new ThreadLocal<>();

    public static WebDriver getDriver(){
        return driverStorage.get();
    }

    public static void setDriver(WebDriver driver){
        driverStorage.set(driver);
    }

    public static void unload() {
        driverStorage.remove();
    }
}
