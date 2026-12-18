Feature: Hexa Clothes End to End Purchase
Scenario: Register new user and place an order
Given user launches Hexa Clothes website
When user clicks Login button
And user clicks Register here
And user enters registration details
And user clicks Register button
And user clicks Login button again
And user enters registered email and password
And user clicks Login submit button
And user clicks All Products
And user adds Mens T-Shirt to cart
And user opens shopping cart
And user clicks Proceed to Checkout
And user enters shipping and payment details
And user clicks Place Order button
Then order should be placed successfully
