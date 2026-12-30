# SuperDuper Market API

SuperDuper Market is the backend for an online store. It sits between the
website and the database: it takes requests, checks who is allowed to do what,
and sends back the right data.

## Built with
- Java and Spring Boot
- MySQL
- Insomnia and JUnit for testing

## What it can do
- Log in as a customer or an admin
- Browse products and filter them by category, price and subcategory
- View all categories, one category, or the products in a category
- Let admins add, update and delete categories
- Let logged-in customers see their cart add to it, and clear it

## How it works
Each request goes through the same layers:

```mermaid
flowchart LR
    W[Website] --> C[Controller]
    C --> S[Service]
    S --> R[Repository]
    R --> D[(MySQL database)]
```

Controller -> Service -> Repository -> Database

## Screenshots
### Store home page
![Store home page](screenshots/home.png)

### Shopping cart
![Shopping cart](screenshots/cart.png)

### Testing with Insomnia
![Insomnia test passing](screenshots/insomnia.png)
## How to run it
1. Run `database/create_database_easyshop.sql` in MySQL Workbench
2. Set the `DB_PASSWORD` environment variable to your MySQL password
3. Run `ECommerceApplication`
4. Open `http://localhost:8080/products`

## Interesting code: fixing the search bug
Some products never showed up in the store. The Smartphone had its own page,
but it was missing from the full product list.

The search had an extra filter that ran every time:

```java
.filter(Product::isFeatured)
```

It hid every product that wasn't marked as featured, even when nobody asked
for that. I wrote a test that expected 12 products and got 5. After I removed
the filter, the test passed.
