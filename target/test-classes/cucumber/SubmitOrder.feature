@tag
Feature: Purchase the order from Ecommerce Website
I want to use this template for my future file

Background:
Given I landed on Ecommerce Page

@Regression
Scenario Outline: Positive Test of Submitting the order
Given Logged in with username <name> and password <password>
When I add product <productName> to Cart
And Checkout <productName> and submit the order
Then "THANKYOU FOR THE ORDER." message is displayed on confirmationPage

Examples:
| name                 | password  | productName |
| emailnew@example.com | Xyz@12345 | ZARA COAT 3 |
