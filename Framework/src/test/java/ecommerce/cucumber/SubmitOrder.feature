

  Feature: Purchase order from Ecoomerce website

    Background: User is on Ecommerce page

    Scenario Outline:User makes purchase
      Given User logged in with username <username> and password <password>
      When User adds product <productName> to the cart
      And Checkout <productName> and submit order
      Then "THANKYOU FOR THE ORDER." message should be displayed on confirmation page


      Examples:
        | username            | password  | productName |
        |smrtsneha@gmail.com  | Bnym2615  | ZARA COAT 3 |