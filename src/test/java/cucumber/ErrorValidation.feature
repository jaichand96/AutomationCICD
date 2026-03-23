@tag
Feature: Error Validation


@tag2
Scenario Outline:
Error validation test
Given I landed on Ecommerce Page
Given Logged in with username <name> and password <password>
Then "Incorrect email or password." message is displayed

Examples:
| name			| password  | 
| lpa@gmail.com | Lpa@0976 | 