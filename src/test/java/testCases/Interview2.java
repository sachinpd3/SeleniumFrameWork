package testCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Properties;
import java.util.Set;

/**
 * Pagination using Selenium
 */
public class Interview2 extends BaseTest2{

    @Test(groups = {"sanity"})
    void pagination(){
       List<WebElement> pagination= getThreadLocal().findElements(By.xpath("//*[@id='pagination']//a"));
       boolean flag=false;
       int count=1;
       while(count<pagination.size()){
           List<WebElement> lt= getThreadLocal().findElements(By.xpath("//h2[text()='Pagination Web Table']/..//table//tr"));
           for(int i=1;i<lt.size();i++){
               String device=getThreadLocal().findElement(By.xpath("//h2[text()='Pagination Web Table']/..//table//tr["+i+"]//td[2]")).getText();
               if(device.equals("Television")){
                   String price=  getThreadLocal().findElement(By.xpath("//h2[text()='Pagination Web Table']/..//table//tr["+i+"]//td[3]")).getText();
                   System.out.println(price);
                   flag=true;
               }
           }
           if(flag){
               break;
           }else{
                pagination.get(count).click();
           }
           count++;
       }

       getThreadLocal().switchTo().newWindow(WindowType.TAB);
   }
}




