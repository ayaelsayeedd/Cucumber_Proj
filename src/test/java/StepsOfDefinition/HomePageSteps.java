package StepsOfDefinition;

import Hooks.Hooks;
import MyPages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import Hooks.Hooks;
import java.sql.Driver;

public class HomePageSteps {
    HomePage MyHomePage = new HomePage(Hooks.Driver);

    @Given("User Navigated to the Home Page")
    public void VerifyThatUserIsNavigatedToTheHomePage()
    {
        Assert.assertEquals(Hooks.Driver.getCurrentUrl(),"https://www.demoblaze.com/");
    }

    @When("User Clicked On Phones Category")
    public void VerifyUserClickedOnPhoneCategory()
    {
        MyHomePage.ClickOnCategory(3);
    }

    @Then("All phone products appears")
    public void VerifyPhonesProductsOnlyDisplayed()
    {
        Assert.assertEquals(MyHomePage.GetProductSize(),7);
    }

}
