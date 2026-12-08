package TESTES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PAGES.LoginPage;

public class LoginTest {
WebDriver driver;
@BeforeMethod
public void launch() {
	driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	
}
@Test
public void verifyTitle() {
	LoginPage lp=new LoginPage(driver);
	String act=driver.getTitle();
	System.out.println(act);
	String exp="Swag Labs";
	Assert.assertEquals(act, exp);
}
@Test
public void verifyUserCanLoginWithValidCredentials() {
	LoginPage lp=new LoginPage(driver);
	lp.login("standard_user", "secret_sauce");
	String act=driver.getCurrentUrl();
	String exp="https://www.saucedemo.com/inventory.html";
	Assert.assertEquals(exp,act);

}
@Test
public void verifyinvalidusercannotlogin() {
	LoginPage lp=new LoginPage(driver);
	lp.login("standard", "sauce");
	String act=driver.getCurrentUrl();
	String exp="https://www.saucedemo.com/";
	Assert.assertEquals(exp,act);
}
@Test
public void verifyblankuserscannotlogin()
{
	LoginPage lp=new LoginPage(driver);
	lp.enterpassword("secret_sauce");
	lp.clickonlogin();
	String act=driver.getCurrentUrl();
	String exp="https://www.saucedemo.com/";
	Assert.assertEquals(exp,act);

}
}
