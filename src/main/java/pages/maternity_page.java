package pages;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class maternity_page extends StartupPage {

//	TC-1 Locators
	By getUsernameTextfieldLocator = By.id("username_id");
	By getPasswordTextboxLocator = By.xpath("//input[@id='password']");
	By getSignInButtonLocator = By.xpath("//button[@id='login']");
	By getMaternityLocator = By.xpath("//a[@href='#/Maternity']");
//	TC-2 and 3 Locators
	By getAnchorTagLocatorForMaternityList =  By.xpath("//a[contains(text(),'" + "Maternity List" + "')]");
	By getAnchorTagLocatorForPayments = By.xpath("//a[contains(text(),'" + "Payments" + "')]");
	By getAnchorTagLocatorForReports = By.xpath("//a[contains(text(),'" + "Reports" + "')]");

//	TC-4 Locators
	By getButtonLocatorForRegister = By.xpath("//button[contains(text(),'" + "Register" + "')]");
	By getButtonLocatorForLast = By.xpath("//button[contains(text(),'" + "Last" + "')]");
	By searchBarId = By.id("quickFilterInput");
	By editInformationOfField = By.id("maternityPats");
	By getDateRangeButton = By.cssSelector("td [data-hover='dropdown']");
	By getAllMaternityPatientCheckbox = By.xpath("//label[contains(text(),'View all Maternity Patient')]/span");
	By calendarFromDropdown =  By.xpath("(//input[@id='date'])[1]");
	By calendarToDropdown  = By.xpath("(//input[@id='date'])[2]");
	By getStarIconLocator =  By.xpath("//i[contains(@class,'icon-favourite')]/..");
//	TC-5 Locators
	By getEditHusbandField = By.xpath("//input[@id='patHusbandName']");
	By getRowsOfResult = By.xpath("//div[not(contains(@class,'hidden'))]/div[@row-id]");
	public By getHusbandNameByRowIndex(String index) {
	    return By.xpath("(//div[@role='gridcell' and @col-id='HusbandName'])[" + index + "]");
	}
//	TC-6 Locators
	By getButtonLocatorForOk = By.xpath("//button[contains(text(),'" + "OK" + "')]");
	public By getActualEddDates =  By.xpath("//div[@role='gridcell' and @col-id='ExpectedDeliveryDate']");


	public maternity_page(WebDriver driver) {
		super(driver);
	}

	/**
	 * @Test1.1 Method to log in to the Health App using valid credentials.
	 *
	 * @param expectedData : Map<String, String> containing the username and password.
	 *                      The "username" key corresponds to the user's username and
	 *                      the "password" key corresponds to the user's password.
	 * 
	 * @description This method fills the username and password text fields with the values
	 *              from the provided map, and clicks on the sign-in button to log in to the Health App.
	 * 
	 * @return Boolean : Returns true if the login process is initiated successfully, otherwise false.
	 * 
	 * @author Yaksha
	 */
	public boolean loginToHealthAppByGivenValidCredetial(Map<String, String> expectedData) throws Exception {
		Boolean textIsDisplayed = false;
		try {
			WebElement usernametextFieldWebElement = commonEvents.findElement(getUsernameTextfieldLocator);
			commonEvents.highlightElement(usernametextFieldWebElement);
			commonEvents.sendKeys(getUsernameTextfieldLocator, expectedData.get("username"));

			WebElement passwordtextFieldWebElement = commonEvents.findElement(getPasswordTextboxLocator);
			commonEvents.highlightElement(passwordtextFieldWebElement);
			commonEvents.sendKeys(getPasswordTextboxLocator, expectedData.get("password"));

			WebElement signinButtonWebElement = commonEvents.findElement(getPasswordTextboxLocator);
			commonEvents.highlightElement(signinButtonWebElement);
			commonEvents.click(getSignInButtonLocator);
			textIsDisplayed = true;
		} catch (Exception e) {
			throw e;
		}
		return textIsDisplayed;
	}

	/**
	 * @Test1.2 Method to scroll down to the Maternity tab and click on it.
	 * 
	 * @param null : This method does not take any parameters.
	 * 
	 * @description This method verifies the presence of the Maternity tab, scrolls to it using JavaScript,
	 *              highlights the element, clicks on it, and waits for the URL to contain "Maternity/PatientList".
	 * 
	 * @return Boolean : Returns true if the scroll action and click on the Maternity tab were successful, otherwise false.
	 * 
	 * @author YAKSHA
	 */
	
	public boolean scrollDownAndClickMaternityTab() throws Exception {
		boolean scrolledTillElemet = false;
		try {
			JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
			WebElement radiologyTab = commonEvents.findElement(getMaternityLocator);
			jsExecutor.executeScript("arguments[0].scrollIntoView(true);", radiologyTab);
			jsExecutor.executeScript("window.scrollBy(0, -50)");
			commonEvents.highlight(radiologyTab);
			commonEvents.click(radiologyTab);

			// Wait for the URL to contain "Maternity/PatientList"
			commonEvents.waitForUrlContains("Maternity/PatientList", 10);

			scrolledTillElemet = true;
		} catch (Exception e) {
			throw e;
		}
		return scrolledTillElemet;
	}

	/**
	 * @Test1.3 Method to verify the URL of the Maternity page.
	 * 
	 * @param null : This method does not take any parameters.
	 * 
	 * @description This method retrieves the current URL of the page and returns it for verification to ensure
	 *              that the user is on the correct Maternity page.
	 * 
	 * @return String : Returns the current URL of the page as a string.
	 * 
	 * @author YAKSHA
	 */
	
	public String verifyMaternityPageUrl() throws Exception {
		try {
			String titleToVerify = commonEvents.getCurrentUrl();
			return titleToVerify;
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test2 : about the method
	 * 
	 * @param : null
	 * @description : This method clicks on the maternity dropdown arrow and
	 *              verifies the visibility of its sub-modules such as "Maternity
	 *              List", "Payments", and "Reports".
	 * @return : boolean - Returns true if all sub-modules are visible, otherwise
	 *         false.
	 * @throws : Exception - if there is an issue interacting with the dropdown
	 *           arrow or verifying the sub-modules.
	 * @author : YAKSHA
	 */
	
	
	public boolean clickMaternityArrowAndVerifySubModules() throws Exception {
		boolean subModulesVisible = false;
		try {

			// Click the maternity dropdown arrow to expand the sub-modules
			commonEvents.click(getMaternityLocator);

			// Locate the sub-modules under the maternity section
			WebElement maternityList = commonEvents.findElement(getAnchorTagLocatorForMaternityList);
			WebElement payments = commonEvents.findElement(getAnchorTagLocatorForPayments);
			WebElement reports = commonEvents.findElement(getAnchorTagLocatorForReports);

			// Store the located sub-modules in a list for easy iteration
			List<WebElement> options = Arrays.asList(maternityList, payments, reports);

			// Verify that each sub-module is visible by checking its height
			for (int i = 0; i < options.size(); i++) {
				WebElement option = options.get(i);
				commonEvents.highlight(option);
				System.out.println("Is " + option.getText() + " visible : " + option.isDisplayed());
				if (!option.isDisplayed()) {
					subModulesVisible = false;
					throw new Exception("Sub-module visibility check failed for: " + option.getText());
				}
			}

			// Return true if all sub-modules are visible, otherwise false
			subModulesVisible = true;
		} catch (Exception e) {
			// Throw a descriptive error with additional context
			throw new Exception("Failed to verify maternity sub-modules visibility. Reason: " + e.getMessage(), e);
		}

		return subModulesVisible;
	}

	/**
	 * @Test3 : about the method
	 * 
	 * @param : null
	 * @description : This method verifies if the user is able to successfully
	 *              navigate between the "Payments", "Reports", and "Maternity List"
	 *              sub-tabs within the Maternity module.
	 * @return : boolean - Returns true if navigation between all sub-tabs is
	 *         successful, otherwise false.
	 * @throws : Exception - if there is an issue clicking the sub-tab or if the
	 *           expected URL is not found.
	 * @author : YAKSHA
	 */
	public boolean verifyNavigationBetweenMaternitySubModules() throws Exception {
		try {
			// Navigate to the "Payments" sub-tab and verify the URL
			commonEvents.click(getAnchorTagLocatorForPayments);
			commonEvents.waitForUrlContains("Maternity/Payments/PaymentPatientList", 5);

			// Navigate to the "Reports" sub-tab and verify the URL
			commonEvents.click(getAnchorTagLocatorForReports);
			commonEvents.waitForUrlContains("Maternity/Reports", 5);

			// Navigate to the "Maternity List" sub-tab and verify the URL
			commonEvents.click(getAnchorTagLocatorForMaternityList);
			commonEvents.waitForUrlContains("Maternity/PatientList", 5);

			// If all navigations are successful, return true
			return true;
		} catch (Exception e) {
			// Throw a descriptive error with additional context
			throw new Exception("Navigation between maternity sub-modules failed. Reason: " + e.getMessage(), e);
		}
	}
	
	/**
	 * @Test4 Method to verify the visibility of all components in the Maternity List sub-module.
	 * 
	 * @param null : This method does not take any parameters.
	 * 
	 * @description This method checks the visibility of all essential components in the Maternity List sub-module, 
	 *              including the search bar, date range buttons, patient checkboxes, and other UI elements.
	 *              It highlights each element and verifies if it is displayed. If any element is not visible, 
	 *              it throws an exception with a message specifying which component failed the visibility check.
	 * 
	 * @return boolean : Returns true if all components are visible, otherwise false.
	 * 
	 * @author YAKSHA
	 */
	public boolean verifyMaternityComponentsAreVisible() throws Exception {

		boolean areAllFieldsDisplayed = false;
		try {
			// Navigate to the "Maternity List" sub-tab and verify the URL

			
			WebElement searchBarId1 = commonEvents.findElement(searchBarId);
			WebElement editInformationOfField1 = commonEvents.findElement(editInformationOfField);
			WebElement getDateRangeButton1 = commonEvents.findElement(getDateRangeButton);
			WebElement allMaternityPatientCheckbox = commonEvents.findElement(getAllMaternityPatientCheckbox);
			WebElement calendarFromDropdown1 = commonEvents.findElement(calendarFromDropdown);
			WebElement calendarToDropdown1 = commonEvents.findElement(calendarToDropdown);
			WebElement starIconLocator = commonEvents.findElement(getStarIconLocator);

			List<WebElement> options = Arrays.asList(searchBarId1, editInformationOfField1, getDateRangeButton1, allMaternityPatientCheckbox,
					calendarFromDropdown1, calendarToDropdown1, starIconLocator);

			for (int i = 0; i < options.size(); i++) {
				WebElement option = options.get(i);
				commonEvents.highlight(option);
				if (!option.isDisplayed()) {
					areAllFieldsDisplayed = false;
					throw new Exception("Visibility check failed for: " + option.getText());
				}
			}
			areAllFieldsDisplayed = true;
		} catch (Exception e) {
			// Throw an exception with a meaningful message if any UI component is not found
			throw new Exception("Failed to verify if all fields are displayed!", e);
		}
		// Return the result of the visibility check
		return areAllFieldsDisplayed;
	}

	/**
	 * @Test5 about this method
	 * 
	 * @param : null
	 * @description : This method edits the patient's first name and husband's name,
	 *              and verifies that the updated husband's name is correctly
	 *              reflected in the patient details.
	 * @return : boolean - true if the patient's details are successfully updated
	 *         and verified, false otherwise.
	 * @throws : Exception - if there is an issue finding or updating the patient
	 *           details.
	 * @author : YAKSHA
	 */
	public boolean editPatientInformationAndVerify() throws Exception {
		String patientFirstName = "Akshit";
		Random random = new Random();
		long randomNumber = 1000L + (long) (random.nextDouble() * 9000L);
		String updatedHusbandName = "Husband" + randomNumber;

		try {
			WebElement editInformationField = commonEvents.findElement(editInformationOfField);
			commonEvents.highlight(editInformationField).sendKeys(editInformationField, patientFirstName);
			Thread.sleep(3000);
			commonEvents.sendKeys(editInformationField, Keys.TAB);

			WebElement editHusbandNameField = commonEvents.findElement(getEditHusbandField);
			commonEvents.highlight(editHusbandNameField).sendKeys(editHusbandNameField, updatedHusbandName);

			commonEvents.click(getButtonLocatorForRegister);

			commonEvents.click(getAnchorTagLocatorForPayments);
			commonEvents.click(getAnchorTagLocatorForMaternityList);

			List<WebElement> rowsElements = commonEvents.getWebElements(getRowsOfResult);
			System.out.println("Number of elements : " + rowsElements.size());

			// Navigate to the last page if the "Last" button is enabled
			WebElement lastButton = commonEvents.findElement(getButtonLocatorForLast);
			if (lastButton.isEnabled()) {
				commonEvents.highlight(lastButton).click(lastButton);
			}

			// Verify the updated husband's name
			
			String totalNumberOfVisibleRows = String.valueOf(rowsElements.size());
			WebElement actualHusbandNameElement = commonEvents
					.findElement(getHusbandNameByRowIndex(totalNumberOfVisibleRows));
			String actualHusbandName = commonEvents.getText(actualHusbandNameElement);
			System.out.println("Actual Husband Name : " + actualHusbandName);
			System.out.println("Updated Husband Name : " + actualHusbandName);

			if (actualHusbandName.trim().contains(updatedHusbandName.trim())) {
				return true;
			} else {
				throw new Exception("Verification failed: Updated husband's name does not match the expected value.");
			}
		} catch (Exception e) {
			throw new Exception("Failed to edit and verify patient information due to: " + e.getMessage(), e);
		}
	}

	/**
	 * @Test6.1 about this method verifyUrlContains()
	 * 
	 * @param buttonText : String - The partial url text to verify
	 * @description : This method checks whether the current URL contains the
	 *              specified text
	 * @return : boolean
	 * @throws : Exception - if there is an issue getting the URL
	 * @author : YAKSHA
	 */
	public boolean verifyUrlContains(String urlTextToVerify) throws Exception {
		try {
			commonEvents.waitForUrlContains(urlTextToVerify, 0);
			return true;
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * @Test6.2 about this method applyDateFilter()
	 * 
	 * @param : String, String
	 * @description : Applies the date filter with date range
	 * @return : boolean
	 * @throws : Exception - if there is an issue finding or filling the date fields
	 * @author : YAKSHA
	 */
	public boolean applyDateFilter(String fromDate, String toDate) throws Exception {
		try {
			String fromDay, fromMonth, fromYear, toDay, toMonth, toYear;
			fromDay = fromDate.split("-")[0];
			fromMonth = fromDate.split("-")[1];
			fromYear = fromDate.split("-")[2];
			toDay = toDate.split("-")[0];
			toMonth = toDate.split("-")[1];
			toYear = toDate.split("-")[2];
			WebElement fromDateDropdown = commonEvents.findElement(calendarFromDropdown);
			WebElement toDateDropdown = commonEvents.findElement(calendarToDropdown);
			commonEvents.highlight(fromDateDropdown).sendKeys(fromDateDropdown, fromDay)
					.sendKeys(fromDateDropdown, fromMonth).sendKeys(fromDateDropdown, fromYear);
			commonEvents.highlight(toDateDropdown).sendKeys(toDateDropdown, toDay).sendKeys(toDateDropdown, toMonth)
					.sendKeys(toDateDropdown, toYear);
			commonEvents.click(getButtonLocatorForOk);
		} catch (Exception e) {
			throw e;
		}
		return true;
	}
	
	/**
	 * @Test6.3 @Test7.2 about this method verifyResultsAppointmentDateFallsWithin()
	 * 
	 * @param fromDate : String - The start date of the range in "dd-MM-yyyy"
	 *                 format.
	 * @param toDate   : String - The end date of the range in "dd-MM-yyyy" format.
	 * @description : This method applies the specified date range and verifies that
	 *              all appointment dates in the results fall within that range.
	 * @return : boolean - true if all dates are within the specified range, false
	 *         if any date is outside the range.
	 * @throws : Exception - if there is an issue finding the date range fields or
	 *           parsing the dates.
	 * @author : YAKSHA
	 */
	public boolean verifyResultsAppointmentDateFallsWithin(String fromDate, String toDate) throws Exception {
		try {
			// Formatters for date conversion
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			Thread.sleep(3000); // To let the results gets refreshed

			// Parse the from and to dates
			LocalDate from = LocalDate.parse(fromDate, formatter);
			LocalDate to = LocalDate.parse(toDate, formatter);

			// Retrieve the list of dates from the results
			List<WebElement> actualDatesAfterFilterApplied = commonEvents.getWebElements(getActualEddDates);

			for (WebElement dateElement : actualDatesAfterFilterApplied) {
				commonEvents.highlight(dateElement);
				String dateText = dateElement.getText();

				try {
					// Convert the date string to LocalDate
					LocalDate date = LocalDate.parse(dateText, inputFormatter);

					// Check if the date is within the specified range
					if (date.isBefore(from) || date.isAfter(to)) {
						System.out.println("Date " + dateText + " is outside the range " + fromDate + " to " + toDate);
						return false;
					}
				} catch (Exception e) {
					System.out.println("Date parsing failed for: " + dateText);
					return false;
				}
			}
			return true;

		} catch (Exception e) {
			throw new Exception("Failed to verify dates within the specified range due to: " + e.getMessage(), e);
		}
	}

}
