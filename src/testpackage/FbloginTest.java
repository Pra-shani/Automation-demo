package testpackage;


import org.testng.annotations.Test;

import pagepackage.FbloginPage;

public class FbloginTest  extends BaseclassFb {
	
	
	@Test
	public void testLogin() {
		FbloginPage ob=new FbloginPage(driver);
		ob.setValues("abd@gmail.com","abdg23345");
		ob.login();
	}

}
