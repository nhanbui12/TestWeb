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
import org.openqa.selenium.chrome.ChromeOptions as ChromeOptions
import org.openqa.selenium.remote.DesiredCapabilities as DesiredCapabilities
import com.kms.katalon.core.webui.driver.DriverFactory as DriverFactory
import org.openqa.selenium.WebDriver as WebDriver

WebUI.callTestCase(findTestCase('Log in role customer'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.scrollToElement(findTestObject('TC1/Page_Home - CuaHangDongHo - Sky Clouds/p_Xem thm_card-title text-center'), 10)

WebUI.mouseOver(findTestObject('TC1/Page_Home - CuaHangDongHo - Sky Clouds/img_Xem thm_card-img-top product-img'))

WebUI.click(findTestObject('TC1/Page_Home - CuaHangDongHo - Sky Clouds/a_Xem thm_btn details-btn btn-outline-primary'))

WebUI.scrollToElement(findTestObject('TC1/Page_ChiTietSanPham - Sky Clouds/input__btn btn-outline-dark form-control'), 10)

WebUI.click(findTestObject('Object Repository/TC1/Page_ChiTietSanPham - Sky Clouds/input__btn btn-outline-dark form-control'))

WebUI.click(findTestObject('Object Repository/TC1/Page_ChiTietSanPham - Sky Clouds/a_SKY CLOUDS_nav-link text-dark'))

WebUI.click(findTestObject('Object Repository/TC1/Page_GioHang - Sky Clouds/a_Gi tm tnh 990,000 VN_btn btn-outline-primary'), 
    FailureHandling.STOP_ON_FAILURE)

WebUI.scrollToElement(findTestObject('TC1/Page_ThongTinDonHang - Sky Clouds/input_a ch giao hng_dc'), 5)

WebUI.setText(findTestObject('Object Repository/TC1/Page_ThongTinDonHang - Sky Clouds/input_a ch giao hng_dc'), 'abc, HCM')

WebUI.scrollToElement(findTestObject('TC1/Page_ThongTinDonHang - Sky Clouds/input_Quay li_payment'), 5)

WebUI.click(findTestObject('Object Repository/TC1/Page_ThongTinDonHang - Sky Clouds/input_Quay li_payment'))

WebUI.waitForElementClickable(findTestObject('TC1/Page_ThongTinDonHang - Sky Clouds/Page_Chn phng thc thanh ton (Test)/div_Th ni a v ti khon ngn hng_list-bank-item-inner'), 
    5)

WebUI.click(findTestObject('TC1/Page_Chn phng thc thanh ton (Test)/div_QR_list-method-button'))

WebUI.scrollToElement(findTestObject('TC1/Page_ThongTinDonHang - Sky Clouds/Page_Chn phng thc thanh ton (Test)/div_Th ni a v ti khon ngn hng_list-bank-item-inner'), 
    5)

WebUI.click(findTestObject('TC1/Page_ThongTinDonHang - Sky Clouds/Page_Chn phng thc thanh ton (Test)/div_Th ni a v ti khon ngn hng_list-bank-item-inner'))

WebUI.delay(2)

WebUI.setText(findTestObject('TC1/Page_ThongTinDonHang - Sky Clouds/Page_Thanh ton qua Ngn hng NCB/input_Th ni a_card_number_mask'), 
    '9704198526191432198')

WebUI.setText(findTestObject('TC1/Page_Thanh ton qua Ngn hng NCB/input_S th_cardHolder'), 'NGUYEN VAN A')

WebUI.sendKeys(findTestObject('TC1/Page_ThongTinDonHang - Sky Clouds/Page_Thanh ton qua Ngn hng NCB/input_Qu khch vui lng nhp Tn ch th_cardDate'), 
    '7')

WebUI.delay(1)

WebUI.sendKeys(findTestObject('TC1/Page_ThongTinDonHang - Sky Clouds/Page_Thanh ton qua Ngn hng NCB/input_Qu khch vui lng nhp Tn ch th_cardDate'), 
    '15')

WebUI.delay(2)

WebUI.click(findTestObject('TC1/Page_Thanh ton qua Ngn hng NCB/span_Hy thanh ton_ubtn-text'))

WebUI.delay(2)

WebUI.click(findTestObject('TC1/Page_Thanh ton qua Ngn hng NCB/span_Khng ng_ubtn-text'))

WebUI.waitForElementClickable(findTestObject('TC1/Page_Xc thc OTP/input_Xc thc OTP_otpvalue'), 5)

WebUI.setText(findTestObject('TC1/Page_Xc thc OTP/input_Xc thc OTP_otpvalue'), '123456')

WebUI.click(findTestObject('TC1/Page_Xc thc OTP/span_Hy_ubtn-text'))

WebUI.delay(5)

String actualText = WebUI.getText(findTestObject('Object Repository/TC1/Page_KetQuaThanhToan - Success - Sky Clouds/p'))

String expectText = 'Thanh toán thành công!'

WebUI.verifyMatch(actualText, expectText, false)

WebUI.closeBrowser()

