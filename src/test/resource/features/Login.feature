Feature: Login functionality

Scenario: Login with valid credentials
Given User  navigates to login page
When User enters valid email address "amotoori12345678@gmail.com" into email field
And User has entered valid password "12345" into password field
And User clicks on login button 
Then User should get successful logged in
@smoke
Scenario: Login with invalid credentials
Given User  navigates to login page
When User enters invalid email address "amotooricap129@gmail.com" into email field
And User enters invalid password "1234567890" into password field
And User clicks on login button 
Then User should get a warning message

Scenario: Login with valid email and invalid password
Given User  navigates to login page
When User enters valid email address "amotooricap9@gmail.com" into email field
And User enters invalid password "1234567890" into password field
And User clicks on login button
Then User should get a warning message

Scenario: Login with invalid email and valid password
Given User  navigates to login page
When User enters invalid email address "amotooricap129@gmail.com" into email field
And User enters invalid password "12345" into password field
And User clicks on login button 
Then User should get a warning message

Scenario: Login without providing any credentials
Given User  navigates to login page
When User dont enter  email address  into email field
And User dont password  into password field
And User clicks on login button 
Then User should get a warning message







