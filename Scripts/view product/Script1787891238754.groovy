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

WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.automationexercise.com/')

WebUI.click(findTestObject('Object Repository/view product/Page_Automation Exercise/a_Signup  Login'))

WebUI.click(findTestObject('Object Repository/view product/Page_Automation Exercise - Signup  Login/input_New User Signup_name'))

WebUI.setText(findTestObject('Object Repository/view product/Page_Automation Exercise - Signup  Login/input_Login to your account_email'), 
    'hanyfahhana@gmail.com')

WebUI.setEncryptedText(findTestObject('Object Repository/view product/Page_Automation Exercise - Signup  Login/input_Login to your account_password'), 
    '3V9W6UWH6RIx6NKbk3VQ7g==')

WebUI.doubleClick(findTestObject('Object Repository/view product/Page_Automation Exercise - Signup  Login/section_Login to your accountYour email or _db8851'))

WebUI.setEncryptedText(findTestObject('Object Repository/view product/Page_Automation Exercise - Signup  Login/input_Login to your account_password'), 
    '3V9W6UWH6RIx6NKbk3VQ7g==')

WebUI.click(findTestObject('Object Repository/view product/Page_Automation Exercise - Signup  Login/button_Login'))

WebUI.setText(findTestObject('Object Repository/view product/Page_Automation Exercise - Signup  Login/input_Login to your account_email'), 
    'hanyfahhana17@gmail.com')

WebUI.click(findTestObject('Object Repository/view product/Page_Automation Exercise - Signup  Login/button_Login'))

WebUI.click(findTestObject('Object Repository/view product/Page_Automation Exercise/a_View Product'))

WebUI.setText(findTestObject('Object Repository/view product/Page_Automation Exercise - Product Details/input_Write Your Review_name'), 
    'hana')

WebUI.setText(findTestObject('Object Repository/view product/Page_Automation Exercise - Product Details/input_Write Your Review_email'), 
    'hanyfahhana17@gmail.com')

WebUI.setText(findTestObject('Object Repository/view product/Page_Automation Exercise - Product Details/textarea_Write Your Review_review'), 
    'bagus kok')

WebUI.click(findTestObject('Object Repository/view product/Page_Automation Exercise - Product Details/button_Submit'))

WebUI.closeBrowser()

