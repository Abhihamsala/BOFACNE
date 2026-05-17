Feature: Google feature
   
   Background:
    Given I open "chrome" browser
     When I launch google site
    
 @Smoketest
 Scenario: Validate  google  site launching
   Then I should see "Google"  titled page
   And endclose site
   
 @smoketest
   Scenario: Validate the search box
   When I enter for "Bhargava" word in search box and hit ENTER key
   
  