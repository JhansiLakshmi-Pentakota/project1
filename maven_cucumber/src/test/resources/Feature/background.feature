Feature: login to HRM Application
Background:
Given user is on HRMLogin page"http://opensource.demo.orangehrm"
@ValidCredentials
Scenario:Login with valid credentials
When user enters username as "Admin" and password as "admin123"
Then user should be able to login successfully and new page op
@MissingUsername
Scenario:Login with blank username
When User enters username as""and password as"admin123"
Then User should be able to see a message"Required"below Username