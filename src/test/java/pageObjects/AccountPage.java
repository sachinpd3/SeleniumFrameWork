package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AccountPage extends Basepage {

    public AccountPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Locators for "My Account" section
    @FindBy(xpath = "//h2[text()='My Account']")
    private WebElement myAccountHeader;

    @FindBy(xpath = "//a[contains(@href, 'account/edit')]")
    private WebElement editAccountInfo;

    @FindBy(xpath = "//a[contains(@href, 'account/password')]")
    private WebElement changePassword;

    @FindBy(xpath = "//a[contains(@href, 'account/address')]")
    private WebElement modifyAddressBook;

    @FindBy(xpath = "//a[contains(@href, 'account/wishlist')]")
    private WebElement modifyWishList;

    // Locators for "My Orders" section
    @FindBy(xpath = "//h2[text()='My Orders']")
    private WebElement myOrdersHeader;

    @FindBy(xpath = "//a[contains(@href, 'account/order')]")
    private WebElement viewOrderHistory;

    @FindBy(xpath = "//a[contains(@href, 'account/download')]")
    private WebElement downloads;

    @FindBy(xpath = "//a[contains(@href, 'account/reward')]")
    private WebElement rewardPoints;

    @FindBy(xpath = "//a[contains(@href, 'account/return')]")
    private WebElement returnRequests;

    @FindBy(xpath = "//a[contains(@href, 'account/transaction')]")
    private WebElement transactions;

    @FindBy(xpath = "//a[contains(@href, 'account/recurring')]")
    private WebElement recurringPayments;

    // Locators for "My Affiliate Account" section
    @FindBy(xpath = "//h2[text()='My Affiliate Account']")
    private WebElement myAffiliateAccountHeader;

    @FindBy(xpath = "//a[contains(@href, 'account/affiliate/add')]")
    private WebElement registerAffiliateAccount;

    // Locators for "Newsletter" section
    @FindBy(xpath = "//h2[text()='Newsletter']")
    private WebElement newsletterHeader;

    @FindBy(xpath = "//a[contains(@href, 'account/newsletter')]")
    private WebElement subscribeNewsletter;

    // Action methods
    public String getMyAccountHeaderText() {
        return myAccountHeader.getText();
    }

    public void clickEditAccountInfo() {
        editAccountInfo.click();
    }

    public void clickChangePassword() {
        changePassword.click();
    }

    public void clickModifyAddressBook() {
        modifyAddressBook.click();
    }

    public void clickModifyWishList() {
        modifyWishList.click();
    }

    public void clickViewOrderHistory() {
        viewOrderHistory.click();
    }

    public void clickDownloads() {
        downloads.click();
    }

    public void clickRewardPoints() {
        rewardPoints.click();
    }

    public void clickReturnRequests() {
        returnRequests.click();
    }

    public void clickTransactions() {
        transactions.click();
    }

    public void clickRecurringPayments() {
        recurringPayments.click();
    }

    public void clickRegisterAffiliateAccount() {
        registerAffiliateAccount.click();
    }

    public void clickSubscribeNewsletter() {
        subscribeNewsletter.click();
    }
}