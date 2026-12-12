# language: en
@demo
Feature: Demo shop login
  As a shopper
  I want to sign in to the demo shop
  So that I can browse the catalog

  Background:
    Given the demo shop login page is open

  Scenario: Successful login
    When I log in as "demo" with password "demo"
    Then the catalog is shown

  Scenario: Wrong password
    When I try to log in as "demo" with password "wrong"
    Then the login error is "Invalid credentials"

  # Один сценарий — несколько наборов данных.
  # Каждая строка Examples выполняется как отдельный тест.
  Scenario Outline: Empty credentials
    When I try to log in as "<username>" with password "<password>"
    Then the login error is "<error>"

    Examples:
      | username | password | error                |
      |          | demo     | Username is required |
      | demo     |          | Password is required |
