package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PremiumSummaryPage extends BasePage {

	public PremiumSummaryPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	@FindBy(xpath = "//span[contains(text(),'Total Premium')]/following-sibling::span")
	WebElement txtTotalPremium;

	@FindBy(xpath = "//span[contains(text(),'Base Premium')]/following-sibling::span")
	WebElement txtBasePremium;

	@FindBy(xpath = "//span[contains(text(),'Recommended Add-ons')]/following-sibling::span")
	WebElement txtRecommendedAddons;

	@FindBy(xpath = "//span[contains(text(),'Other Add-ons')]/following-sibling::span")
	WebElement txtOtherAddons;

	public void scrollToTop() {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,0);");
	}

	public double getBasePremium() {
		scrollToElement(txtBasePremium);
		return convertToDouble(txtBasePremium.getText());
	}

	public double getTotalPremium() {
		return convertToDouble(txtTotalPremium.getText());
	}

	public double getRecommendedAddons() {
		return convertToDouble(txtRecommendedAddons.getText());
	}

	public double getOtherAddons() {
		return convertToDouble(txtOtherAddons.getText());
	}

	private double convertToDouble(String amount) {
		return Double.parseDouble(amount.replace("₹", "").replace(",", "").trim());
	}

}
