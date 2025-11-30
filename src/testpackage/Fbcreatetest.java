package testpackage;



import org.testng.annotations.Test;

import pagepackage.CreatePage;

public class Fbcreatetest extends CreateFbbaseClass{
		
	@Test
	public void testlogin() {
		CreatePage ob=new CreatePage(driver);
		ob.createPage();
		//Verify the title
		String actualTitle = ob.getPageTitle();
		String expectedTitle = "Facebook";  
		
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("TITLE VERIFICATION PASSED ");
		} else {
			System.out.println("TITLE VERIFICATION FAILED ");
		}

//		Assert.assertEquals(actualTitle, expectedTitle, "Title verification failed!");
//		
//		System.out.println("Title Verified Successfully: " + actualTitle);

		
ob.signup();
}


	

}
