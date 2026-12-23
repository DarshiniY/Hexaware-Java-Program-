# Task 4 – Acceptance Criteria

Acceptance Criteria define the conditions that must be satisfied for a User Story to be considered complete. They are written using the Given / When / Then format.

## US02 – Search Products

**User Story:** As a customer, I want to search for products by name, so that I can quickly find the items I need.

**Scenario 1 – Search for an available product**

- Given: The customer is on the product browsing page.
- When: The customer enters "Milk" in the search bar.
- Then: The application should display all matching milk products.

**Scenario 2 – Search for an unavailable product (Negative Scenario)**

- Given: The customer is on the product browsing page.
- When: The customer searches for a product that is unavailable.
- Then: The application should display "No products found."

## US05 – Add Products to Cart

**User Story:** As a customer, I want to add products to my cart, so that I can collect the groceries I want to purchase.

**Scenario – Add an available product**

- Given: The customer is viewing an available grocery product.
- When: The customer clicks the Add to Cart button.
- Then: The product should be added to the cart and the cart count should increase.

## US06 – Update Product Quantity

**User Story:** As a customer, I want to update the quantity of products in my cart, so that I can change the number of items I need.

**Scenario – Update product quantity**

- Given: The customer's cart contains two packets of rice.
- When: The customer changes the quantity to three.
- Then: The cart should display three packets and update the total price accordingly.

## US08 – Pay Using UPI

**User Story:** As a customer, I want to pay for my grocery order using UPI, so that I can complete my purchase conveniently.

**Scenario – Successful UPI payment**

- Given: The customer has products in the cart and has selected UPI as the payment method.
- When: The customer completes a valid UPI payment.
- Then: The application should confirm the payment and create the order successfully.

## US10 – View Current Order Status

**User Story:** As a customer, I want to view the current status of my order, so that I can know whether it is confirmed, packed, dispatched or delivered.

**Scenario – View order status**

- Given: The customer has placed an order successfully.
- When: The customer opens the order tracking page.
- Then: The application should display the current order status.