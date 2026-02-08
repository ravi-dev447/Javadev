Feature: Search functionality
Scenario: User searchs for a valid product
Given User open application
When User enters valid product "HP" into search box field
And User clicks on search button
Then User should get valid product displayed

Scenario: User searchs for a invalid product
Given User open application
When User enters invalid product "Honda" into search box field
And User clicks on search button
Then User should get invalid product message

Scenario: User searchs without any product
Given User open application
When User enters no product into search box field
And User clicks on search button
