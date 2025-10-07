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

WebUI.openBrowser('https://localhost:44324/')

WebUI.maximizeWindow()

WebUI.delay(2)

WebUI.click(findTestObject('Object Repository/TC1/Page_Home - CuaHangDongHo - Sky Clouds/a_ng k_nav-link btn btn-outline-primary text-dark'))

WebUI.setText(findTestObject('Object Repository/TC1/Page_DangNhap - Sky Clouds/input_UserName_Input_UserName'), 'admin')

WebUI.setEncryptedText(findTestObject('Object Repository/TC1/Page_DangNhap - Sky Clouds/input_Password_Input_Password'), 
    'hUKwJTbofgPU9eVlw/CnDQ==')

WebUI.delay(2)

WebUI.click(findTestObject('Object Repository/TC1/Page_DangNhap - Sky Clouds/button_Remember me_btn btn-outline-primary _1c68a0'))

WebUI.waitForElementClickable(findTestObject('TC2/Page_Home - CuaHangDongHo - Sky Clouds/a_Qun l sn phm_nav-link text-dark'), 
    5)

WebUI.click(findTestObject('TC2/Page_Home - CuaHangDongHo - Sky Clouds/a_Qun l sn phm_nav-link text-dark'))

WebUI.scrollToElement(findTestObject('TC2/Page_Home - TaiKhoan - Sky Clouds/a_abcgmail.com_btn btn-outline-dark rounded'), 
    0)

WebUI.click(findTestObject('TC2/Page_Home - TaiKhoan - Sky Clouds/a_abcgmail.com_btn btn-outline-dark rounded'))

WebUI.delay(2)

WebUI.scrollToElement(findTestObject('TC2/Page_KhoaTaiKhoan - Sky Clouds/input_Thi gian kha kt thc_btn btn-outline-warning'), 
    10)

WebUI.click(findTestObject('TC2/Page_KhoaTaiKhoan - Sky Clouds/input_Thi gian kha kt thc_btn btn-outline-warning'))

WebUI.click(findTestObject('TC2/Page_KhoaTaiKhoan - Sky Clouds/button_Xin cho Admin_nav-link btn btn-outli_66152b'))

WebUI.callTestCase(findTestCase('Log in role customer'), [:], FailureHandling.STOP_ON_FAILURE)

String ac = WebUI.getText(findTestObject('Object Repository/TC2/Page_TaiKhoanBiKhoa - Sky Clouds/h1_ng nhp_text-danger'))

String ex = 'Tài khoản bị khóa'

WebUI.verifyMatch(ac, ex, false)

