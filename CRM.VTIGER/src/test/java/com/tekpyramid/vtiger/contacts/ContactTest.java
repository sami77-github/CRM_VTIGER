package com.tekpyramid.vtiger.contacts;

import org.testng.annotations.Test;

public class ContactTest {

	@Test(groups = "SmokeTest")
	public void createContact() {
		System.out.println("createorg is executed");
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
