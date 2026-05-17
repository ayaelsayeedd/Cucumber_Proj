package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hooks {
    //public static 3shan mynf3sh a inherit from hooks class 3shan by3ml mshakel
    public static WebDriver Driver;
    @Before(order = 1)
    public void SetUP()
    {
        Driver=new ChromeDriver();
        Driver.get("https://www.demoblaze.com/");
        Driver.manage().window().maximize();
    }

//    @After
//    public void Quit()
//    {
//        Driver.quit();
//    }
}
