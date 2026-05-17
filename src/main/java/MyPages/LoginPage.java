package MyPages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.sql.Driver;
import java.time.Duration;

public class LoginPage {
    WebDriver Driver;
    WebDriverWait Mywait;
    public final By Username = By.id("loginusername");
    public final By Password = By.id("loginpassword");
    public final By LoginButton = By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[2]");
    public final By CloseButton = By.xpath("//*[@id=\"logInModal\"]/div/div/div[3]/button[1]");
    public final By LoginPageTittle=By.xpath("//*[@id=\"logInModalLabel\"]");


    public LoginPage(WebDriver Driver)
    {
        this.Driver=Driver;
        Mywait=new WebDriverWait(Driver, Duration.ofSeconds(8));
    }
    public void EnterUserName(String EnteredUsername)
    {
        Mywait.until(ExpectedConditions.visibilityOfElementLocated(Username)); //CHECK THAT THE ELEMENT BECAME VISIBLE IN THE FILE(SOURcE CODE)
        Mywait.until(ExpectedConditions.visibilityOf(Driver.findElement(Username))).sendKeys(EnteredUsername);

    }
    public void EnteredPassword(String EnteredPassword)
    {
        Mywait.until(ExpectedConditions.visibilityOfElementLocated(Password));
        Mywait.until(ExpectedConditions.visibilityOf(Driver.findElement(Password))).sendKeys(EnteredPassword);
        //Driver.findElement(Password).sendKeys(EnteredPassword);
    }
    public void ClickLogin()
    {
        Mywait.until(ExpectedConditions.visibilityOfElementLocated(LoginButton));
        Mywait.until(ExpectedConditions.elementToBeClickable(Driver.findElement(LoginButton))).click();
        //Driver.findElement(LoginButton).click();
    }
    public void ClickOnCloseButton()
    {
        Mywait.until(ExpectedConditions.visibilityOfElementLocated(CloseButton));
        Mywait.until(ExpectedConditions.elementToBeClickable(Driver.findElement(CloseButton))).click();
       // Driver.findElement(CloseButton).click();
    }
    public boolean CheckLoginPageIsDisplayed()
    {
        Mywait.until(ExpectedConditions.visibilityOfElementLocated(LoginPageTittle));
        return Mywait.until(ExpectedConditions.visibilityOf(Driver.findElement(LoginPageTittle))).isDisplayed();
       // return Driver.findElement(LoginPageTittle).isDisplayed();
    }
    // to handle popup menu (when running negative scenario
    public String GetAlertMessage()
    {
        Alert MyAlert=Mywait.until(ExpectedConditions.alertIsPresent());
        return MyAlert.getText();
    }

}
