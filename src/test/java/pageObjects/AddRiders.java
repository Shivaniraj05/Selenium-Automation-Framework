package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddRiders extends BasePage {

	public AddRiders(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//span[contains(text(),'Recommended Addons')]")
	WebElement txtAddOns;

	@FindBy(xpath = "(//span[text()='Other Add-ons'])[1]")
	WebElement txtOtherAddOns;

	public void selectCheckbox(String riderName) {

		List<WebElement> checkboxes = driver.findElements(By.xpath("//input[@name='" + riderName + "']"));

		for (WebElement checkbox : checkboxes) {
			if (checkbox.isDisplayed()) {
				click(checkbox);
				return;
			}
		}
	}

	public void selectRiders() {

		scrollToElement(txtAddOns);

		selectCheckbox("Unlimited Restoration");
		selectCheckbox("Optima Well-being");
	}

	public void selectOtherRiders() {

		scrollToElement(txtOtherAddOns);
		click(txtOtherAddOns);

		selectCheckbox("Hospital Cash Benefit");
	}

}
