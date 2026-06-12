package util;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class ElementAvailablity {

    private WebDriver driver;

    public ElementAvailablity(WebDriver driver){
        this.driver=driver;
    }

    /*
    use below method to handle sync issue

     */
    public boolean getElementStatus(By obj,long time){
        long waitTime = time/3;
        WebElement obj1= new WebDriverWait(driver,Duration.ofSeconds(20)).until(ExpectedConditions.visibilityOfElementLocated(obj));
        try{
            return new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.visibilityOfElementLocated(obj)).isDisplayed();
        }catch (Exception e)
        {

        }
        try{
            return !new WebDriverWait(driver, Duration.ofSeconds(20)).until(ExpectedConditions.numberOfElementsToBeMoreThan(obj,0)).isEmpty();
        }catch (Exception e)
        {

        }
return false;

    }
}
