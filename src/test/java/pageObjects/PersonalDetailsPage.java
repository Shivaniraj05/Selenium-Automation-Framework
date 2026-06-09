package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PersonalDetailsPage extends BasePage {

	public PersonalDetailsPage(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//span[normalize-space()='Self']")
	WebElement btnSelf;

	@FindBy(xpath = "//span[contains(text(),'Self')]/parent::*//div[contains(text(),'Female')]")
	WebElement btnGender;

	@FindBy(xpath = "//span[contains(text(),'Next step')]")
	WebElement btnNext;

	@FindBy(xpath = "//input[@name='Selfage']")
	WebElement txtAge;

	@FindBy(xpath = "//input[@name='pincode']")
	WebElement txtPincode;

	@FindBy(xpath = "//input[@value='false']")
	WebElement radioNo;

	public void scrollToTop() {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,0);");
	}

	public void selectDetails() {
		click(btnSelf);
		click(btnGender);
		click(btnNext);
	}

	public void enterDetails(String age, String pincode) {
		type(txtAge, age);
		type(txtPincode, pincode);

	}

	public void selectExistingPolicyNo() {
		click(radioNo);

	}

	public void clickPremium() {
		List<WebElement> buttons = driver.findElements(By.xpath("//span[contains(text(),'Calculate Premium')]"));
		for (WebElement btn : buttons) {
			if (btn.isDisplayed() && btn.isEnabled()) {
				scrollToElement(btn);
				click(btn);
				break;
			}
		}
	}

}
