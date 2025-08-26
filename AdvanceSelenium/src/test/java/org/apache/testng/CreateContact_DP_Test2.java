package org.apache.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContact_DP_Test2 
{
	
	@Test(dataProvider = "getData")
	public void createContactTest(String firstName , String lastName,long phoneNumber)
	{
		System.out.println("FirstName :"+ firstName + ", LastName:" + lastName +", phoneNumber :"+phoneNumber);
		
	}
	
	@DataProvider
	public Object[][] getData()
	{
		Object[][] objArr = new Object[3][3];
		objArr[0][0] = "deepak";
		objArr[0][1] = "hr";
		objArr[0][2] =  9987654438l;
		
		objArr[1][0] = "Sam";
		objArr[1][1] = "sh";
		objArr[1][2] =  998765443l;
		
		objArr[2][0] = "jhon";
		objArr[2][1] = "smith";
		objArr[2][2] =  998765443l;
		
		return objArr;
	}

}
