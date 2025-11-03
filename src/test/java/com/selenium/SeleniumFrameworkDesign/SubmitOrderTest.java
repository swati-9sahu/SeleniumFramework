package com.selenium.SeleniumFrameworkDesign;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.TestComponents.BaseTest;
import com.pageObjects.CartPage;
import com.pageObjects.CheckoutPage;
import com.pageObjects.ConfirmationPage;
import com.pageObjects.OrderPage;
import com.pageObjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";
	@Test(dataProvider = "getData", groups= {"Purchase"})
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {
	
		
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"), input.get("password"));

		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();

		Boolean match = cartPage.verifyProductDisplay(input.get("product"));
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();

		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
	@Test(dependsOnMethods = {"submitOrder"})
	public void orderHistoryTest() {
		ProductCatalogue productCatalogue = landingPage.loginApplication("emailnew@example.com", "Xyz@12345");
		OrderPage orderPage = productCatalogue.goToOrdersPage();
	Assert.assertTrue(orderPage.verifyOrderDisplay(productName));
	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
	/*	HashMap<String, String> map = new HashMap<String, String>();
			map.put("email","emailnew@example.com" );
			map.put("password", "Xyz@12345");
			map.put("product", "ZARA COAT 3");
			
			HashMap<String, String> map1 = new HashMap<String, String>();
			map1.put("email","anshika@gmail.com" );
			map1.put("password", "Iamking@000");
			map1.put("product", "ADIDAS ORIGINAL");*/
		
		List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//com//data//PurchaseOrder.json");
			return new Object[][] {{data.get(0)},{data.get(1)}}; 
			
			//return new Object[][] {{"emailnew@example.com", "Xyz@12345", "ZARA COAT 3"} , {"anshika@gmail.com", "Iamking@000", "ADIDAS ORIGINAL"}};
	}

}
