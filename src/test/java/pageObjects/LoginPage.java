package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;
  public LoginPage(WebDriver driver){
      this.driver=driver;
      PageFactory.initElements(driver,this);
    }

    WebElement webElement=driver.findElement(By.xpath("dff"));

    @FindBy(xpath = "//input[@name='email']")
    private WebElement email;

    @FindBy(xpath = "//input[@name='password']")
    private WebElement password;


    @FindBy(xpath = "//input[@value='Login']")
    private WebElement Loginbtn;

    public void setemail(String mail){
webElement.click();
        email.sendKeys(mail);
    }

public void setPassword(String pwd){
        password.sendKeys(pwd);
}

public void loginclick(){
        Loginbtn.click();
}

}
