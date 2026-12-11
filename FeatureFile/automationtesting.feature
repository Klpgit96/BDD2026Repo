Feature: automationtesting side total validation

Scenario:Register form field validation
Given user launch automationtesting browser
When user enter an automationtesting url "https://demo.automationtesting.in/Register.html"
And click on Register hyperlink in header
And fill required field of register form
Then click on submit button to submit application
And close automationtesting browser

