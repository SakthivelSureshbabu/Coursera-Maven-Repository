Feature: Check User Reviews
Scenario: Print top two user reviews
Given the user is present in "https://www.coursera.org/" main page
When User navigates and clicks on the explore dropdown
And user clicks on the healthcare button
Then user should be able to navigate to the Health page
When the user clicks on the english checkbox on language button and clicks on the psychological first aid
Then user should be able to navigate to the psychological first aid page
When user navigates and clicks on view more reviews
Then learner review and feedback page should be open
When patient prints the top reviews
Then the reviews should be printed