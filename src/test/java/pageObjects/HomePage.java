package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends Basepage{


  public   HomePage(WebDriver driver){
       super(driver);
    }


    @FindBy(xpath = "//a[@title='My Account']")
    private WebElement MyAccount;

    @FindBy(xpath = "//a[text()='Register']")
    private WebElement Register;

    @FindBy(xpath = "//a[text()='Login']")
    private WebElement Login;
    public void MyAccountClick(){
        MyAccount.click();
    }

    public void RegisterClick(){
        Register.click();
    }

    public void LoginClick(){
        Login.click();
    }


}
