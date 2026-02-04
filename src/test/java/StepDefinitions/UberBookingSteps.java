package StepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class UberBookingSteps {

	@Given("User want to select a car type {string} from uber app")
	public void user_want_to_select_a_car_type_from_uber_app(String CarType) {
    System.out.println("step 1: " + CarType);

	}

	@When("User selects car {string} and pick up point {string} and drop location {string}")
	public void user_selects_car_and_pick_up_point_and_drop_location(String CarType, String PicupLocation, String DropLocation) {
	    System.out.println("Step 2: " + CarType+ "" +PicupLocation+ "" +DropLocation );


	}

	@Then("Driver start the journey")
	public void driver_start_the_journey() {
	    System.out.println("step 3");


	}

	@Then("Driver ends the journey")
	public void driver_ends_the_journey() {
	    System.out.println("step 4");


	}

	@Then("User pays {int} USD")
	public void user_pays_usd(Integer Price) {
	    System.out.println("Strp 5: " + Price);


	}
}
