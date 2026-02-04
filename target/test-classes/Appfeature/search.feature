Feature: Amazon Page

Scenario: Navigate to Amazon home page
  Given the user opens a web browser
  When the user navigates to "https://www.amazon.com"
  Then the Amazon home page should be displayed
  And the page title should contain "Amazon"
  And the Amazon logo should be visible

Scenario: Navigate to Amazon sign-in page
  Given the user is on the Amazon home page
  When the user clicks on the "Sign In" button
  Then the sign-in page should be displayed

Scenario: User login with valid credentials
  Given the user is on the Amazon sign-in page
  When the user enters a valid username "anandbugatha88@gmail.com"
  And the user enters a valid password "Anand@123$"
  And the user clicks the "Sign In" button
  Then the user should be successfully logged in
  And the Amazon account home page should be displayed
