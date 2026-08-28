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

WebUI.click(findTestObject('Object Repository/register akun/Page_Automation Exercise/a_Signup  Login'))

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup  Login/input_New User Signup_name'), 
    'hana')

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup  Login/input_New User Signup_email'), 
    'zamaelouyu12@gmail.com')

WebUI.click(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup  Login/button_Signup'))

WebUI.click(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input_Mrs_id_gender2'))

WebUI.setEncryptedText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input__password'), 
    '3V9W6UWH6RIx6NKbk3VQ7g==')

WebUI.selectOptionByValue(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/select_Day123456789101112131415161718192021_40ab5b'), 
    '18', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/select_MonthJanuaryFebruaryMarchAprilMayJun_aa9ebb'), 
    '11', true)

WebUI.selectOptionByValue(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/select_Year20212020201920182017201620152014_f874ed'), 
    '1963', true)

WebUI.click(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/label_Sign up for our newsletter'))

WebUI.click(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/label_Receive special offers from our partners'))

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input__first_name'), 'hana')

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input__last_name'), 'hanifah')

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input_Company_company'), 
    'gtech')

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input_Address 2_address2'), 
    '')

WebUI.click(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input_Address 2_address2'))

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input_(Street address, P.O. Box, Company na_957d3e'), 
    'jakarta')

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input_Address 2_address2'), 
    'jakarta1')

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input__state'), 'ausie')

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input__city'), 'asuiee')

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input__zipcode'), '11222')

WebUI.setText(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/input__mobile_number'), 
    '087776265635')

WebUI.click(findTestObject('Object Repository/register akun/Page_Automation Exercise - Signup/button_Create Account'))

WebUI.click(findTestObject('Object Repository/register akun/Page_Automation Exercise - Account Created/a_Continue'))

WebUI.click(findTestObject('Object Repository/register akun/Page_Automation Exercise/a_Home'))

WebUI.closeBrowser()

