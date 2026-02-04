Feature: Uber Login Functionality
  As a user
  I want to login to Uber
  So that I can access my account

  Scenario: User logs in with valid credentials
    Given the user opens a web browser
    When the user navigates to "https://www.uber.com"
    And the user clicks on the "Login" button
    And the user enters username "validuser@example.com"
    And the user clicks on "Next" button
    And the user enters password "ValidPassword123"
    And the user clicks on "Login" button
    Then the user should see their profile icon

  Scenario: User tries to login with invalid credentials
    Given the user opens a web browser
    When the user navigates to "https://www.uber.com"
    And the user clicks on the "Login" button 
    And the user enters username "invaliduser@example.com"
    And the user clicks on "Next" button
    And the user enters password "WrongPassword123"
    And the user clicks on "Login" button
    Then the user should see an error message "Incorrect email or password"
