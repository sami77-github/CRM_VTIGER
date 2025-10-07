package com.tekpyramid.vtiger.organization;

import org.testng.annotations.Test;

public class CreateOrgTest {

	@Test(groups = "SmokeTest")
	public void createorg() {
		System.out.println("createorg is executed");
	}
	
	@Test(groups = "RegresstionTest")
	public void createorgWithPhno() {
		System.out.println("createorgWithPhno is executed");
	}

	@Test(groups = "RegresstionTest")
	public void createorgWithIndustry() {
		System.out.println("createorgWithIndustry is executed");
	}
}
