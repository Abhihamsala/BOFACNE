Feature: Pagegooglesearch

Scenario: Verify POM of your google page
   Given I open "chrome" browser
   When I launch google site
   Then I enter for "Kingone" in search boxone
 #And endclose site