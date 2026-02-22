package com.vinothqa.tests;

import org.testng.annotations.Test;

import com.vinothqa.base.BaseClass;
import com.vinothqa.pages.FormPage;
import com.vinothqa.pages.HomePage;

public class FormTest extends BaseClass {

	@Test
	public void submitFormTest() {

		HomePage home = new HomePage(driver);
		home.navigateToFormPage();

		FormPage form = new FormPage(driver);
		form.fillForm();
		
	}
}
