Feature: validate sapiens Home paage

  Scenario: validate contact us page
    Given user launch firefox browser
    When user entar an sapiens url "https://sapiens.com/"
    When click on contact US button
    Then user should be navigate to contact us page url "https://sapiens.com/contact-us/"
    And fill contact sales form
    When submit contact sales form
    Then user Select a day and time to schedule a meeting.
    And close firefox browser
