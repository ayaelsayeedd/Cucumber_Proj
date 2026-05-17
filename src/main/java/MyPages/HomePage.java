package MyPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {
    WebDriver Driver;
    WebDriverWait Mywait;
    public final By SignUpButton=By.id("signin2");
    public final By LoginButton=By.id("login2");
    public final By CartButton= By.id("cartur");
    public final By AboutUs=By.cssSelector("//*[@id=\"navbarExample\"]/ul/li[3]/a");
    public final By CategoriesLocator= By.xpath("//*[@id=\"cat\"]");
    public final By ProductsLocator=By.cssSelector("[class=\"col-lg-4 col-md-6 mb-4\"]");

    public final By WelcomeMessage=By.id("nameofuser");

    public  HomePage(WebDriver Driver)
    {
        this.Driver=Driver;
        Mywait=new WebDriverWait(Driver, Duration.ofSeconds(8));
    }
    //
    public int GetProductSize()
    {
        List<WebElement>ALL_Products=Mywait.until(ExpectedConditions.visibilityOfAllElements(Driver.findElements(ProductsLocator)));
        return ALL_Products.size();
    }
    public void ClickOnSignUp()
    {
        Mywait.until(ExpectedConditions.visibilityOfElementLocated(SignUpButton));
        Driver.findElement(SignUpButton).click();
    }
    public void ClickOnLogin()
    {
        Mywait.until(ExpectedConditions.visibilityOfElementLocated(LoginButton));
        Driver.findElement(LoginButton).click();
    }
    public void ClickOnCart()
    {
        Mywait.until(ExpectedConditions.visibilityOfElementLocated(CartButton));
        Driver.findElement(CartButton).click();
    }
    public void ClickOnAboutUS()
    {
        Mywait.until(ExpectedConditions.visibilityOfElementLocated(AboutUs));
        Driver.findElement(AboutUs).click();
    }
    public void ClickOnCategory(int index )
    {
        Mywait.until(ExpectedConditions.visibilityOfElementLocated(CategoriesLocator));
        List<WebElement> ALL_Categories= Mywait.until(ExpectedConditions.visibilityOfAllElements(Driver.findElements(CategoriesLocator)));
        ALL_Categories.get(index).click();
    }
    public String GetWelcomeMessage(){
        Mywait.until(ExpectedConditions.visibilityOfElementLocated(WelcomeMessage));
        return Mywait.until(ExpectedConditions.visibilityOf( Driver.findElement(WelcomeMessage))).getText();
    }

}
