package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass  
{
	@Test(groups={"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info("*******Starting TC001_AccountRegistrationTest ******* ");
		try {
		HomePage hp =new HomePage(driver);
		hp.clickMyAccount();
		logger.info("*******Clicked On My Account ******* ");
		hp.clickRegister();
		
		AccountRegistrationPage regpage =new AccountRegistrationPage(driver);
		logger.info("*******Filling Details ******* ");

		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTelephone(randomNumber());
		String password=randomAlphaNumaric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		logger.info("*****Validating ******* ");

		String confmsg=regpage.getConfirmationMsg();
		if(confmsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test Failed");
			logger.debug("Debug....");
			Assert.assertTrue(false);

		}
		//Assert.assertEquals(confmsg,"Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			
			Assert.fail();
		}
		logger.info("*****Finish Testing ******* ");

	}
}
