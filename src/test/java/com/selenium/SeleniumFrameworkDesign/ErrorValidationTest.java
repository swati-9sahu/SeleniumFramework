package com.selenium.SeleniumFrameworkDesign;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.TestComponents.BaseTest;
import com.TestComponents.Retry;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.pageObjects.CartPage;
import com.pageObjects.ProductCatalogue;

public class ErrorValidationTest extends BaseTest {
	@Test(groups= {"ErrorHandling"}, retryAnalyzer = Retry.class)
	public void loginErrorValidation() throws IOException {
		landingPage.loginApplication("emailnew@example.com", "Xyz@123");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());
	}

	@Test
	public void productErrorValidation() throws InterruptedException {
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("emailnew1@example.com", "Xyz@12345"); //use another account to login so that both test cases run parallel
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
	}

}
