Feature: This feature allows user to do login into the app
  Author : Begaiym
  Reviewer : Chirag

  Background:
    Given user open website
    And verify user is on login page

  @Smoke  @Chirag
  Scenario: Verify user can login into application
    When user enter username "admin" and password "admin123"
    Then verify home page is displayed

  @Regression @Paulina
  Scenario Outline: Verify user cannot login with invalid credentials
    When user enter username "<username>" and password "<password>"
    Then verify invalid login error message is displayed

    Examples:
      | username | password |
      | user     | test123  |
      | admin    | test123  |
      | user     | admin123 |
      | admin    |          |
      |          |          |

  Scenario: Verify dropdown option
    Then verify dropdown option
      | Art      |
      | Baby     |
      | Books    |
      | Business |
      | Watches  |


  Scenario: Verify data in the website
    Then verify table data
      | Airi Satou             | Accountant             | Tokyo         | 11 | 28         | $162,700   |
      | Angelica RamosChief    | Executive Officer(CEO) | London        | 47 | 2009-10-09 | $1,200,000 |
      | Ashton CoxJunior       | Technical Author       | San Francisco | 66 | 2009-01-12 | $86,000    |
      | Bradley GreerSoftware  | Engineer               | London        | 41 | 2012-10-13 | $132,000   |
      | Brenden WagnerSoftware | Engineer               | San Francisco | 28 | 2011-06-07 | $206,850   |
      | Brielle Williamson     | Integration Specialist | New York      | 61 | 2012-12-02 | $372,000   |
      | Bruno NashSoftware     | Engineer               | London        | 38 | 2011-05-03 | $163,500   |
      | Caesar VancePre        | -Sales Support         | New York      | 21 | 2011-12-12 | $106,450   |
      | Cara StevensSales      | Assistant              | New York      | 46 | 2011-12-06 | $145,600   |
      | Cedric KellySenior     | Javascript Develope    | Edinburgh     | 22 | 2012-03-29 | $433,060   |
