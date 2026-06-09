package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AddRiders;
import pageObjects.HomePage;
import pageObjects.PersonalDetailsPage;
import pageObjects.PremiumSummaryPage;
import testBase.BaseClass;

public class PremiumValidationTest extends BaseClass {

	@Test
	public void VerifyPremium() throws Exception {

		logger.info("========== Premium Validation Test Started ==========");

		try {

			logger.info("Opening Home Page");

			HomePage home = new HomePage(driver);
			home.selectPlan();

			logger.info("Plan Selected");

			PersonalDetailsPage details = new PersonalDetailsPage(driver);
			details.scrollToTop();
			details.selectDetails();

			details.enterDetails("25", "226021");

			logger.info("Personal Details Entered");

			details.selectExistingPolicyNo();
			details.clickPremium();

			logger.info("Navigated to Riders Page");

			AddRiders riders = new AddRiders(driver);
			riders.selectRiders();
			riders.selectOtherRiders();

			logger.info("Navigated to Premium Summary Page");

			PremiumSummaryPage summary = new PremiumSummaryPage(driver);
			summary.scrollToTop();

			logger.info("Fetching Premium Details");
			double basePremium = summary.getBasePremium();
			double recommendedAddons = summary.getRecommendedAddons();
			double otherAddons = summary.getOtherAddons();
			// gst not found
			double totalPremium = summary.getTotalPremium();

			double expectedTotal = basePremium + recommendedAddons + otherAddons;

			logger.info("Base Premium : " + basePremium);
			logger.info("Recommended Addons : " + recommendedAddons);
			logger.info("Other Addons : " + otherAddons);
			logger.info("Expected Total : " + expectedTotal);
			logger.info("Actual Total : " + totalPremium);

			Assert.assertEquals(totalPremium, expectedTotal, 0.01, "Premium Calculation Mismatch");

			logger.info("Premium validation passed successfully");

			System.out.println("PASS - Premium calculation is correct");

			logger.info("========== Test Completed Successfully ==========");

		} catch (AssertionError ae) {
			logger.error("Assertion Failed: " + ae.getMessage());

			System.out.println("FAIL - Premium validation failed");

			throw ae;
		}

		catch (Exception e) {

			logger.error("Exception occurred during test execution", e);

			Assert.fail("Test Failed Due To Exception: " + e.getMessage());
		}

		finally {

			logger.info("========== Premium Validation Test Finished ==========");

		}
	}
}
