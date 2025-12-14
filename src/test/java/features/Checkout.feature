@PlaceOrder
Feature: Place the Order
Scenario Outline: Checkout the product
Given User is on Greenkart landing page
When User searches for product with short name <shortname> and retrieves results
And User adds 4 items to the cart
And Proceeds to checkout
Then Verify the correct item is displayed in checkout page i.e "Tomato"
And Promo code Apply button is displayed
And Place Order Button is displayed
Examples:
|shortname |
|Tom       |