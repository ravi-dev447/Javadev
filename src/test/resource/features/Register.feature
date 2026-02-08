Feature: Registration functionality

Scenario: User creates an account only with mandatory fields
Given User  navigates to register account page
When User enters the below fields
|firstName|Arun                      |
|lastName |Motoori                   |
|email    |"amotooricap129@gmail.com"|
|telephone|1234567890                |
|password |12345                     |
And User selects privacy policy
And User clicks on continue button
Then User account should get created successfully
Scenario: User creates an account with all fields
Given User  navigates to register account page
When User enters the below fields
|firstName|Arun                      |
|lastName |Motoori                   |
|email    |"amotooricap129@gmail.com"|
|telephone|1234567890                |
|password |12345                     |
And User selects for yes for newsletter
And User selects privacy policy
And User clicks on continue button
Then User account should get created successfully






