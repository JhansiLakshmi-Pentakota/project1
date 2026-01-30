package stepdefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class login_demo {
	
	@When("user enters <username> and <password>")
	public void user_enters_username_and_password(String username,String password)throws InterruptedException {
	    driver.get("https://www.saucedemo.com/");
		// Write code here that turns the phrase above into concrete actions
	    //throw new io.cucumber.java.PendingException();
	}

	@When("user clicks on login")
	public void user_clicks_on_login() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("user is navigated to home page")
	public void user_is_navigated_to_home_page() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@When("user enters locked_out_user and secret_sauce")
	public void user_enters_locked_out_user_and_secret_sauce() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@When("user enters jhansi and {int}")
	public void user_enters_jhansi_and(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}


}
