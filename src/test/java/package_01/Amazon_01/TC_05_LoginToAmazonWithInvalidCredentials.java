package package_01.Amazon_01;

import org.testng.Reporter;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.RetryLogic;

public class TC_05_LoginToAmazonWithInvalidCredentials  extends BaseClass{
	
	@Test(retryAnalyzer=RetryLogic.class)
	public void withValidCredentials() throws InterruptedException {
		Reporter.log("Browser is Launched");
		HomePage homepage= new HomePage(driver);
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickOnSignIn();
		
		LoginPage loginPage = new LoginPage(driver);

		loginPage.enteringInValidUserName();
		Reporter.log("UserName is Entered");
		loginPage.continue_click();
		loginPage.enteringInValidPassword();
		Reporter.log(" Invalid Password  is Entered");
		loginPage.clickOnSignInButton();
		Reporter.log("Login is not  Successfull ");

	}


}
