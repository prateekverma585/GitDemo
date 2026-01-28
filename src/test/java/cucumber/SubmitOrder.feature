@tag
Feature:  Purchase the order from Ecommerce	Website

Background:
Given I landed on ECommerce page

Scenario Outline: Positive Test of Submitting the order
Given Logged in with username <name> and password <password>
When  I add a product <productName> from the cart
And   Checkout <productName> and submit the order
Then  "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage

Examples:
|username						|password						| productName			|
|veenarecordsinc@gmail.com		|SitaramHanuman@123				| ZARA COAT 3			|