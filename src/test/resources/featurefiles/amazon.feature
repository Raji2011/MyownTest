Feature: to verify search box

Scenario: to enter valid product
Given To launch the amazon browser
When to search products
  | samsung     | iphone    | moto   |
  | samsung s24 | iphone16  | moto 50|
  | samsung s25 | iphone15  | moto 60|

Then to click login

Scenario: to enter valid product
Given To launch the amazon browser
When to search products
  | samsung | samsung s25 |
  | iphone  | iphone 15   |

Then to click login