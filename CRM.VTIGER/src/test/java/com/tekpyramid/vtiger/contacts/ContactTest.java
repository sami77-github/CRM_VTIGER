package com.tekpyramid.vtiger.contacts;

import org.testng.annotations.Test;

public class ContactTest {

	@Test(groups = "SmokeTest")
	public void createContact() {
		System.out.println("createorg is executed");
		String BROWSER = System.getProperty("browser");
		String URL = System.getProperty("url");
		String USERNAME = System.getProperty("username");
		String PASSWORD = System.getProperty("password");
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
	}
	
	@Test(groups = "RegresstionTest")
	public void createContactWithSupportDate() {
		System.out.println("createorgWithPhno is executed");
	}

	@Test(groups = "RegresstionTest")
	public void createContactWithOrg() {
		System.out.println("createorgWithIndustry is executed");
	}
}
