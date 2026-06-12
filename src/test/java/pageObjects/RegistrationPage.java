package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends Basepage{


   public RegistrationPage(WebDriver driver){
       super(driver);
    }


    @FindBy(xpath = "//input[@name='firstname']")
    private WebElement firstname;

    @FindBy(xpath = "//input[@name='lastname']")
    private WebElement lastname;

    @FindBy(xpath = "//input[@value='Continue']")
    private WebElement btnContinue;

    public  void SetFirstName(String name){
        firstname.sendKeys(name);
    }

    public void SetLastName(String lastname){
        firstname.sendKeys(lastname);
    }

public void clickContinue(){
        btnContinue.click();
}

}
