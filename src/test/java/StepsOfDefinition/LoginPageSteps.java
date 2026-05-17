package StepsOfDefinition;

import Hooks.Hooks;
import MyPages.HomePage;
import MyPages.LoginPage;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.sql.Driver;

public class LoginPageSteps {
    HomePage MyHomePage=new HomePage(Hooks.Driver);
    LoginPage MyLoginPage;

    @Before(order = 2)
    public void  Preconditions_BeforeLoginSteps()
    {
        MyHomePage.ClickOnLogin();
        MyLoginPage= new LoginPage(Hooks.Driver);
    }
    @Given("User Navigated to Login Page")
    public void VerifyThatUSerNavigatedToLoginPage()
    {
        Assert.assertEquals(MyLoginPage.CheckLoginPageIsDisplayed(),true);
    }

    @When("User Enter Valid Username And Valid Password")
    public void userEnterValidUsernameAndValidPassword() {
       MyLoginPage.EnterUserName("aya12345");
       MyLoginPage.EnteredPassword("123");
       MyLoginPage.ClickLogin();

    }
    @When("User Enter {string} And {string}")
    public void userEnterAnd(String Username, String Password) {
        MyLoginPage.EnterUserName(Username);
        MyLoginPage.EnteredPassword(Password);
        MyLoginPage.ClickLogin();

        if(Username.equals("aya12345")&& Password.equals("123"))
        {
            Assert.assertEquals(MyHomePage.GetWelcomeMessage(),"Welcome aya12345");
        }
        else
        {
            Assert.assertEquals(MyHomePage.GetWelcomeMessage(),"Incorrect Username or Password");
        }
    }

    @Then("User is LoggedIn Successfully and Welcome message appears")
    public void userIsLoggedInSuccessfullyAndWelcomeMessageAppears() {
        Assert.assertEquals(MyHomePage.GetWelcomeMessage(),"aya12345");
    }
//invalid

    @When("User Enter Invalid UserName And Password")
    public void userEnterInvalidUserNameAndPassword() {

    }


    @Then("User isn't LoggedIn and Error message appears")
    public void userIsnTLoggedInAndErrorMessageAppears() {
        Assert.assertEquals(MyLoginPage.GetAlertMessage(),"Wrong Message");
    }


}
