package com.orangeHRM.test;

import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;

public class dummyClass2 extends BaseClass{
  
	@Test
	public void dummyTest()
	{
		String title=driver.getTitle();
		assert title.equals("OrangeHRM"):"Test Failed -Title is not Matching";
		System.out.println("Test passed - Title is matching ");
	}
}
