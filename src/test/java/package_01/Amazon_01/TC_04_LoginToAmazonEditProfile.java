package package_01.Amazon_01;

import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.RetryLogic;

public class TC_04_LoginToAmazonEditProfile extends BaseClass {


	@Test(retryAnalyzer=RetryLogic.class)
	public void loginToAmazonAndEditProfile() throws InterruptedException {
		Reporter.log("Browser is Launched");
		HomePage homepage= new HomePage(driver);
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickOnSignIn();
		
		LoginPage loginPage = new LoginPage(driver);

		loginPage.enteringValidUserName();
		Reporter.log("UserName is Entered");
		loginPage.continue_click();
		loginPage.enteringValidPassword();
		Reporter.log("Password  is Entered");
		loginPage.clickOnSignInButton();
		Reporter.log("Login is Successfull ");
		

		
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickOnYourAccount();
		homepage.clickOnEditAddress();
		homepage.clickOnAddAddress();
		homepage.editFullName();
		Reporter.log("Full Name is Entered");
		
		
		
		

		

	}

}
