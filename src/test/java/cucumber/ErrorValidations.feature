@tag
Feature: Error Validation
I want to use this template for my future file


@ErrorValidation
Scenario Outline: Negative Test 
Given I landed on Ecommerce Page
When Logged in with username <name> and password <password>
Then "Incorrect email or password." message is displayed 

Examples:
| name                 | password  | 
| emailnew@example.com | Xyz@123   | 
