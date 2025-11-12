# Ecommerce Store

A minimal, opinionated e-commerce backend (Spring Boot) with a React frontend.
The project demonstrates cart operations, checkout flow, coupon handling, and basic
order analytics.

## What this project does
- Manage a per-user shopping cart with add/clear operations
- Checkout flow that calculates totals and applies coupons
- Simple coupon generation and validation workflow
- Persist orders and provide a lightweight store analytics view
- Expose REST endpoints consumed by a React frontend

## How it Works
- Client requests are routed via REST controllers (Controllers) to business logic
  (Services).
- Services coordinate with DAOs (data access objects) which talk to repositories
  (in-memory implementations in this project).
- Data flows from controllers to services to DAOs, with simple entity models:
  `Item`, `UserCart`, and `Order`.
- The coupon system is shared across checkout, allowing optional discounts.

## Tech Stack
- Backend: Java 21, Spring Boot 3.x, Lombok, Maven
- Frontend: React (Vite-based client)
- Testing: JUnit 5, Mockito
- Persistence: In-memory repositories (for demonstration)

## Getting Started

### Backend Setup
- Clone the repository
- Build the project
  - mvn clean install
- Run the Spring Boot application
  - mvn spring-boot:run

### Frontend Setup
- Change to the frontend client directory
- Install dependencies
  - npm install
- Start dev server
  - npm run dev

## Project Architecture
- Controller -> Service -> DAO -> Repository
- Controllers expose HTTP endpoints and delegate to Services.
- Services contain business logic and orchestrate DAOs.
- DAOs handle data access and interact with Repository implementations.
- Repositories provide in-memory storage and basic CRUD behavior.

## Service overview (short)
- `UserCartService`:
  - Manages user carts: fetch cart, clear cart, add items
- `OrderService`:
  - Handles checkout, order retrieval, and analytics data
- `CouponService`:
  - Generates coupons, applies coupons, and lists available coupons
- `ItemService`:
  - Retrieves items with basic pagination (via DAO)

## Routes (endpoints)
- User cart
  - GET  /user/cart/{userId}        -> fetchUserCartDetails
  - DELETE /user/cart/{userId}        -> clearUserCartDetails
  - POST   /user/cart/add              -> addItemToUserCart (body: AddItemRequestDTO)
- Orders
  - POST /user/order/checkout/{userId} -> checkoutUserCart (body: CheckoutRequestDTO)
  - GET  /user/order/{orderId}         -> getOrderDetails

## Data Models (short)
- `Item`: id, name, cost, description
- `UserCart`: userId, Map<Item, Integer> representing quantities
- `Order`: orderId, userId, List<CartItemDTO>, total, optional coupon data
- `CartItemDTO`: itemId, name, cost, quantity
- DTOs for requests/responses live under `src/main/java/com/learn/ecommerce_store/dto`

## Tests
- Unit tests cover controllers/services:
  - `UserCartTest`, `OrderServiceTest`, `ItemServiceTest`, `CouponServiceTest`
- Run tests with: mvn test

## Directory structure (high-level)
- src/main/java/com/learn/ecommerce_store
  - controller, services, dao, models, dto, repository
- src/test/java/com/learn/ecommerce_store
  - services: UserCartTest, OrderServiceTest, ItemServiceTest, CouponServiceTest
- client
  - React frontend (Vite)

## Troubleshooting
- Ensure Java 21 is installed and MAVEN_HOME points to a compatible Maven.
- If tests fail due to Mockito strict stubbing, consider using argument matchers like any() or null as appropriate.
- Start order of server and client as per the setup above.

### Frontend (Client)

- Directory: `client/`
- Setup
  - Install dependencies
    ```
    cd client
    npm install
    ```
  - Run dev server
    ```
    cd client
    npm run dev
    ```
  - Build
    ```
    cd client
    npm run build
    ```
- Access
  - Open http://localhost:5173 in your browser
- Notes
  - Ensure Node.js version is compatible (18+ recommended)
  - If port conflicts occur, you can override the frontend dev server port in `vite.config.js` or by setting `PORT` environment variable when starting the dev server