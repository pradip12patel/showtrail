import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import org.openqa.selenium.WebElement

import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.WebDriver
import com.kms.katalon.core.webui.driver.DriverFactory

Map<String, Object> prefs = new HashMap<String, Object>()
prefs.put("profile.default_content_setting_values.notifications", 1) // 1 = Allow

ChromeOptions options = new ChromeOptions()
options.setExperimentalOption("prefs", prefs)

WebDriver driver = new org.openqa.selenium.chrome.ChromeDriver(options)
DriverFactory.changeWebDriver(driver)

WebUI.navigateToUrl('https://go.showtrail.app/')

WebUI.delay(3)

WebUI.click(findTestObject('Object Repository/Page_ShowTrail  Plan, Explore, and Enjoy the Event/img'))

WebUI.click(findTestObject('Object Repository/Page_ShowTrail  Plan, Explore, and Enjoy the Event/img_Easy Navigation with QR Scanning_onboar_fd3765'))

WebUI.click(findTestObject('Object Repository/Page_ShowTrail  Plan, Explore, and Enjoy the Event/img_Easy Navigation with QR Scanning_onboar_fd3765'))

WebUI.click(findTestObject('Object Repository/Page_ShowTrail  Plan, Explore, and Enjoy the Event/img_Easy Navigation with QR Scanning_onboar_fd3765'))

WebUI.click(findTestObject('Object Repository/Page_ShowTrail  Plan, Explore, and Enjoy the Event/img_Easy Navigation with QR Scanning_onboar_fd3765'))

WebUI.click(findTestObject('Object Repository/Page_ShowTrail  Plan, Explore, and Enjoy the Event/a'))

String formatted = new Date().format("ddMMyyyy_HHmm")
String email = "s_" + formatted + "@dev.familyone.io"

WebUI.setText(findTestObject('Page_Sign In  ShowTrail/input_Email Address_signin-input'), email)

WebUI.click(findTestObject('Object Repository/Page_Sign In  ShowTrail/button_Email Address_magicLinkBtn'))

WebUI.delay(3) 

WebUI.newTab('')

WebUI.navigateToUrl('https://app.fastmail.com/login/')

WebUI.setText(findTestObject('Page_New Tab/fastmail_email'), GlobalVariable.fastmail_email)

WebUI.click(findTestObject('Page_New Tab/continue_fast'))

WebUI.setText(findTestObject('Page_New Tab/fastmail_password'), GlobalVariable.fastmail_password)

WebUI.click(findTestObject('Page_New Tab/enable_checkbox'))

WebUI.click(findTestObject('Page_New Tab/login_fast'))


try {
   
    WebUI.delay(3)

  if (WebUI.waitForElementVisible(findTestObject('Object Repository/Page_New Tab/Email_Subject_Welcome_ShowTrail'), 10)) {
        // Priority 1: click 'Welcome to ShowTrail'
        WebUI.click(findTestObject('Object Repository/Page_New Tab/Email_Subject_Welcome_ShowTrail'))
        WebUI.comment('Clicked on Welcome ShowTrail email:'  + driver.getCurrentUrl())
		println('Clicked on Welcome ShowTrail email:' + driver.getCurrentUrl())
    }         // Priority 2: If not, click 'Welcome back to ShowTrail'
	else if (WebUI.waitForElementVisible(findTestObject('Object Repository/Page_New Tab/Email_Subject_WelcomeBackTapToLogin'), 10)) {
        WebUI.click(findTestObject('Object Repository/Page_New Tab/Email_Subject_WelcomeBackTapToLogin'))
        WebUI.comment('Clicked on Welcome Back to Login email:'  + driver.getCurrentUrl())
		println('Clicked on Welcome Back to Login email:'  + driver.getCurrentUrl())
    } else  {
        WebUI.comment('No expected emails were found')
		println('No expected emails were found')
    }

} catch (Exception e) {
    WebUI.comment('Exception caught while interacting with emails: ' + e.getMessage())
    WebUI.takeScreenshot()
}


try {
	WebUI.delay(1)

	driver = DriverFactory.getWebDriver()
	String linkUrl = null

	// --- Find the verify link ---
	if (WebUI.waitForElementVisible(findTestObject('Page_New Tab/Login_verify_link'), 5)) {
		WebElement loginLink = WebUI.findWebElement(findTestObject('Page_New Tab/Login_verify_link'))
		linkUrl = loginLink.getAttribute("href")
		WebUI.comment('✅ Found Welcome Back verify link: ' + linkUrl)
	} else if (WebUI.waitForElementVisible(findTestObject('Page_New Tab/Signup_verify_link'), 5)) {
		WebElement signupLink = WebUI.findWebElement(findTestObject('Page_New Tab/Signup_verify_link'))
		linkUrl = signupLink.getAttribute("href")
		WebUI.comment('✅ Found Signup verify link: ' + linkUrl)
	} else {
		WebUI.comment('⚠️ No verify link found')
	}

	// --- Open a new tab and navigate to the link ---
	if (linkUrl != null) {
		WebUI.executeJavaScript("window.open(arguments[0],'_blank')", Arrays.asList(linkUrl))
		WebUI.delay(2)

		// Switch to the new tab
		List<String> tabs = new ArrayList<>(driver.getWindowHandles())
		driver.switchTo().window(tabs.get(tabs.size() - 1))
		WebUI.comment("🧭 Switched to the new tab with URL: " + driver.getCurrentUrl())
	}

} catch (Exception e) {
	WebUI.comment('❌ Exception caught while handling verify link: ' + e.getMessage())
	WebUI.takeScreenshot()
}

WebUI.delay(3)

WebUI.click(findTestObject('Object Repository/Signup_pages/Element/Entermanaul'))
   
   WebUI.setText(findTestObject('Object Repository/Signup_pages/Element/Firstname'), 'sumit')
   
   WebUI.setText(findTestObject('Object Repository/Signup_pages/Element/Middlename'), 'kumar')
   
   WebUI.setText(findTestObject('Object Repository/Signup_pages/Element/Lastname'), 'patel')
   
   WebUI.click(findTestObject('Object Repository/Signup_pages/Element/button_1'))
   
   WebUI.click(findTestObject('Object Repository/Signup_pages/Element/button_2'))
   
   WebUI.click(findTestObject('Object Repository/Signup_pages/Element/div_Please Select your Gender below_genderOption'))
   
   WebUI.click(findTestObject('Object Repository/Signup_pages/Element/button_2'))
   
   WebUI.setText(findTestObject('Object Repository/Signup_pages/Element/address'), '34')
   
   WebUI.delay(3)
   
   // Find all elements matching the TestObject
   List<WebElement> addressList = WebUI.findWebElements(findTestObject('Object Repository/Signup_pages/Element/selectaddress'), 10)
   
   if (addressList.size() > 0) {
	   //Click the first element
	   addressList.get(0).click()
	   WebUI.comment("✅ Clicked on first address in the list")
	   
	   // int randomIndex = new Random().nextInt(addressList.size())
	   // addressList.get(randomIndex).click()
	   // WebUI.comment("✅ Clicked on random address in the list")
   } else {
	   WebUI.comment("⚠️ No address elements found")
   }
   
   WebUI.click(findTestObject('Object Repository/Signup_pages/Element/button_2'))
   
   WebUI.click(findTestObject('Object Repository/Signup_pages/Element/button_3'))
   
   WebUI.click(findTestObject('Object Repository/Signup_pages/Element/button_4'))
   
   WebUI.verifyElementVisible(findTestObject('Page_Sign In  ShowTrail/verify assertion'))
   

  
