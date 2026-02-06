package utility;

import com.github.javafaker.Faker;

public class RandomDataUtility 
{
	
	Faker faker=new Faker();//its a class used to generate fake username,password,email ids
	
	
	public String gettingRandomUsername()//returntype will be there,so string
	{
		return faker.name().username();//name is a predefined method which stores username
		
	}
	
	public String gettingRandomPassword()
	{
		return faker.internet().password();//internet is a predefined method which stores password.
		
	}
	
	public String gettingRandomFullName()
	{
		return faker.name().fullName();
		
	}
	
	public String gettingRandomEmailId()
	{
		return faker.internet().emailAddress();//for email address method is internet
		
	}
	
	public String gettingRandomMobileNo()
	{
		return faker.phoneNumber().cellPhone();//for mobile no method is phonenumber.
		
	}
	
	

}
