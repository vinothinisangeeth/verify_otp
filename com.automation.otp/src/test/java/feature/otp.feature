Feature:user Otp validation demo 

	 		
 Scenario Outline:Verify successfull user registration 
	Given User navigate to the portal
	And User enters the email as "<email>"
	And User clicks on the sendotp button
	And User enters the otp as "<otp>"
	When User cliks on the verify otp button
	Then User logged into a secure area successfull
	
	Examples:
|email                     ||otp|
|practice@expandtesting.com||214365|