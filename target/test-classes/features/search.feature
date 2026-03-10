Feature: Product Search and Sorting

Scenario: Search product and sort by price
Given User launches the Amazon website
When User enters "laptop" in the search box
And User clicks the search button
And User selects sort by "Price: High to Low"
Then Sorted product results should be displayed