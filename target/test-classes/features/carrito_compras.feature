# language: en
@CarritoTest
Feature: Validar funcionalidad del carrito de compras

  Background:
    Given estoy en la aplicación de SauceLabs
    And valido que carguen correctamente los productos en la galeria

  Scenario Outline: Agregar producto al carrito y validar
    When agrego <UNIDADES> del siguiente producto "<PRODUCTO>"
    Then valido el carrito de compra actualice correctamente

    Examples:
      | PRODUCTO                  | UNIDADES |
      | Sauce Labs Backpack       | 1        |
      | Sauce Labs Bolt T-Shirt   | 1        |
      | Sauce Labs Bike Light     | 2        |
