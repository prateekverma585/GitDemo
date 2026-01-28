@tag
	Feature: Error validation
		I want to use this template for my  feature  file
	

		@tag2
		Scenario Outline: Title of your scenario outline
			Given I landed on ECommerce page
			When Logged in with username <name> and password <password>
			Then "Incorrect email or password." message is displayed.
			
			Examples:
				|username						|password						| 
				|veenarecordsinc@gmail.com		|SitaramHanuman@1    			| 

