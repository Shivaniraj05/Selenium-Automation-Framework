package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);

	}

	@FindBy(xpath = "//span[normalize-space()='Optima Secure']")
	WebElement btnErgo;

	@FindBy(xpath = "//span[contains(text(),'Next')]")
	WebElement btnNext;

	@FindBy(xpath = "//span[contains(text(),'Full list')]")
	WebElement btnFullList;

	@FindBy(xpath = "//span[contains(text(),'Close')]")
	WebElement btnClose;

	@FindBy(xpath = "//span[contains(text(),'Continue')]")
	WebElement btnContinue;

	public void selectPlan() {
		click(btnErgo);

		scrollToElement(btnNext);
		click(btnNext);

		click(btnFullList);
		click(btnClose);

		click(btnNext);

		scrollToElement(btnNext);
		click(btnNext);

		scrollToElement(btnContinue);
		click(btnContinue);

	}

}
