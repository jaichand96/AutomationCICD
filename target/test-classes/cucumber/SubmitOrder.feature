
@tag
Feature: Purchase the order from Ecommerce Website

Background:
Given I landed on Ecommerce Page

@tag2
Scenario Outline:
Positive test for submitting the order
Given Logged in with username <name> and password <password>
When I added product <productName> to the cart
And Checkout <productName> and submit the order
Then "THANKYOU FOR THE ORDER." message is displayed on the confirmation page

Examples:
| name			| password  | productName     |
| lpa@gmail.com | Lpa@09876 | ADIDAS ORIGINAL | 