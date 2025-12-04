# Vacation Booking Backend

## Step C: Package Structure
Created the following packages:
- **controllers**: Handles HTTP requests.
- **entities**: Contains domain models and enums.
- **dao**: Interfaces for database operations.
- **services**: Implements business logic.
- **config**: Contains configuration files.
Copied the `application.properties` file into `resources` for application setup.


## Step D: Entity Classes
Created the following entity classes and enum in the `entities` package:
- **Customer**: Represents customers, including relationships with divisions and carts.
- **Division**: Represents divisions, related to countries and customers.
- **Country**: Represents countries, with a one-to-many relationship to divisions.
- **Cart**: Represents customer carts, containing vacation packages and status.
- **CartItem**: Represents individual items in a cart, including vacations and excursions.
- **Vacation**: Represents vacation packages, with related excursions.
- **Excursion**: Represents excursions that are part of vacations and cart items.
- **StatusType**: Enum to represent the cart status (`PENDING`, `ORDERED`, `CANCELLED`).


## Step E: Repository Interfaces
Created the following repository interfaces in the `dao` package, extending `JpaRepository` to enable CRUD operations:
- **CustomerRepository**
- **DivisionRepository**
- **CountryRepository**
- **CartRepository**
- **CartItemRepository**
- **VacationRepository**
- **ExcursionRepository**
**Note** Cross-origin support was enabled for all repositories to allow interaction with the Angular front-end.

## Step F: Services
Created the following classes in the `services` package:
- **PurchaseData**: Contains customer cart and a set of cart items.
- **PurchaseResponse**: Contains an order tracking number.
- **CheckoutService**: Interface defining methods for handling checkout.
- **CheckoutServiceImpl**: Implements business logic for placing orders and generating order tracking numbers.

## Step G: Checkout Logic Implementation

In the `services` package:

- **CheckoutServiceImpl**:
    - Implemented the `placeOrder()` method to process customer purchases.
    - Logic flow:
        1. **Create Cart Object**: The `cart` object is retrieved from the `PurchaseData` and populated.
        2. **Generate Order Tracking Number**: A UUID is generated as the order tracking number.
        3. **Add Cart Items**: The `cartItems` from the purchase are added to the cart.
        4. **Assign Customer to Cart**: The customer data is linked to the cart.
        5. **Save Cart and Customer**: Both the cart and customer are saved to the database via their respective repositories.
        6. **Return Purchase Response**: The response contains the order tracking number, sent back to the front-end.

- **Validation**:
    - Validation checks were added to ensure that required fields (e.g., customer, vacation, cart) are populated.
    - If invalid or incomplete data is provided, a `RuntimeException` is thrown with a relevant message.

## Step H: Endpoint Creation

In the `controllers` package:

- **CheckoutController**:
    - Implemented the `/api/checkout/purchase` endpoint to handle POST requests for purchases.
    - The controller:
        1. Receives purchase data as a JSON object from the front-end.
        2. Calls the `CheckoutServiceImpl` to process the order.
        3. Returns the `PurchaseResponse` with the generated order tracking number.

## Step I: Testing and Validation

- **Postman/Insomnia Testing**:
    - Tested the `/api/checkout/purchase` endpoint using Postman and Insomnia with various customer and cart item data.
    - Validated the response to ensure correct order tracking numbers and saved data.

- **Error Handling**:
    - Tested edge cases, such as missing cart items, invalid customer data, and duplicate entries, to ensure proper error handling and validation.

## Step J: Database and Front-End Integration

- **Database Connection**:
    - Verified connection to MySQL database using Spring Data JPA. Ensured tables were properly created, and data was inserted.

- **Angular Front-End**:
    - The backend was integrated with the Angular front-end application to enable complete end-to-end functionality.
    - Cross-origin resource sharing (CORS) was configured to allow front-end requests.

## Conclusion

This project implements a complete backend system for vacation booking, handling customer information, cart processing, and checkout functionality. The system is fully integrated with an Angular front-end and a MySQL database, ensuring that customers can place vacation orders efficiently.
