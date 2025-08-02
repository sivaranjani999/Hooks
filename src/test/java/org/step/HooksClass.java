package org.step;

import io.cucumber.java.Before;

public class HooksClass extends BaseClass1
{

	@Before
	public void browser()
	{
		browserSetup("https://www.facebook.com");
	}
	
	
		
	}


