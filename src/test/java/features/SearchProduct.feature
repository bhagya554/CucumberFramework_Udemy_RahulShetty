Feature: Search for product
@Search
  Scenario Outline: Product Search experience in home and offers page
    Given User is on Greenkart landing page
    When User searches for product with short name <shortname> and retrieves results
    Then User searches for product with same short name <shortname> in offers page
    And verify the landingPageProductName and OfferPage product name matches
  Examples:
    |shortname|
    |Tom      |
    |Bee      |

