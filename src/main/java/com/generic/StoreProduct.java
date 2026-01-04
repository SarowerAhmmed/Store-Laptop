package com.generic;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.selenium.page.factory.SeleniumPageObjectModel;

public class StoreProduct {

	public void getProduct() {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/");
		driver.manage().window().maximize();
		// GUI wait=
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(3));
		// HTML loading
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		SeleniumPageObjectModel pf = new SeleniumPageObjectModel(driver);
		WebElement laptopBtn = pf.getLaptopBtn();
		laptopBtn.click();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// 1st laptop wait=explicit wait /WebDriver wait= 3

		WebElement firstlaptop = pf.getFirstLaptop();

		WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(7));
		explicitWait.until(ExpectedConditions.elementToBeClickable(firstlaptop));

		List<WebElement> productName = pf.getProductName();

		// count of list = size()
		System.out.println("Total product name = " + productName.size());
		// all name =loop
		for (int i = 0; i < productName.size(); i++) {

			System.out.println("Product Name = "+productName.get(i).getText());
		}

		List<WebElement> productPrice = pf.getProductPrice();

		// count of list = size()
		System.out.println("Total product price = " + productPrice.size());
		// all price = loop
		
		List<Integer> allPrice = new ArrayList<>();//need sorting
		
		for (int i = 0; i < productPrice.size(); i++) {
			int eachPrice =Integer.parseInt(productPrice.get(i).getText().replace("$", ""));
			System.out.println("Product price = "+eachPrice);
			allPrice.add(eachPrice);
		}
		
		System.out.println(allPrice);
		
		Collections.sort(allPrice);//sort
		System.out.println(allPrice);
		//variable after sorting
		int max = allPrice.get(0);//700
		int secondmax = allPrice.get(0);///700
		int thirdmax = allPrice.get(0);//700
		
		for (int i = 0; i < allPrice.size(); i++) {
			int eachPrice =allPrice.get(i);
			
			if(eachPrice>max) {
				thirdmax=secondmax;
				secondmax=max;
				max=eachPrice;
			}
		}
		
		System.out.println("Max price = "+max);
		System.out.println("2nd Max price = "+secondmax);
		System.out.println("3rd Max price = "+thirdmax);
		
		driver.quit();
	}

}
