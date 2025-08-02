package org.step;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HookStep1 extends BaseClass1
{

	@When("user should enter username and password")
	public void user_should_enter_username_and_password()
	{
		findId("email").sendKeys("sivaranjani");
		findId("pass").sendKeys("677839");
	   
	}
	@When("user should click the login button")
	public void user_should_click_the_login_button()
	{
	    click(findName("login"));
	}
	@Then("user should verify the success message")
	public void user_should_verify_the_success_message() throws InterruptedException
	{
	 close();
	}

}
