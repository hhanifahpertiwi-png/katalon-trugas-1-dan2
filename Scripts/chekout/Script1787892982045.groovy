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

WebUI.click(findTestObject('Object Repository/chekout/Page_Automation Exercise/a_Signup  Login'))

WebUI.setText(findTestObject('Object Repository/chekout/Page_Automation Exercise - Signup  Login/input_Login to your account_email'), 
    'hanyfahhana17@gmail.com')

WebUI.setEncryptedText(findTestObject('Object Repository/chekout/Page_Automation Exercise - Signup  Login/input_Login to your account_password'), 
    '3V9W6UWH6RIx6NKbk3VQ7g==')

WebUI.sendKeys(findTestObject('Object Repository/chekout/Page_Automation Exercise - Signup  Login/input_Login to your account_password'), 
    Keys.chord(Keys.ENTER))

WebUI.click(findTestObject('Object Repository/chekout/Page_Automation Exercise/a_Cart'))

WebUI.click(findTestObject('Object Repository/chekout/Page_Automation Exercise - Checkout/a_Proceed To Checkout'))

WebUI.setText(findTestObject('Object Repository/chekout/Page_Automation Exercise - Checkout/textarea_If you would like to add a comment_a4f199'), 
    'order')

WebUI.click(findTestObject('Object Repository/chekout/Page_Automation Exercise - Checkout/a_Place Order'))

WebUI.closeBrowser()

