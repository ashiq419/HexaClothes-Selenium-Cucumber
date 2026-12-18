package step;

import baseclass.base;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class hooks extends base {

	@Before
	public void before() {
		launch();
		max();
		implicitWait();
		url("https://hexaclothes.netlify.app/");
	}

	@After
	public void after() {
		quit();
	}

}
