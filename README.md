# Inventory API Paging Starter

A Spring Boot inventory API backed by PostgreSQL. It includes the `Supplier` and `Product` relationship, derived queries, paging and sorting, and DTO responses. The database tables are created by `schema.sql`. Use this project as a starting point for managing schema changes with migrations.

## Run locally

Clone the project and point it at your own repository:

```sh
git clone https://github.com/kalviumcommunity/sw-inventory-api-paging-starter.git
cd sw-inventory-api-paging-starter
git remote set-url origin https://github.com/YOUR-USERNAME/YOUR-REPO.git
```

Create the new, empty repository under your own GitHub account first.

Install Java 21 and PostgreSQL. Start PostgreSQL, then create two fresh databases owned by the role you will use for the app:

```sh
createdb -U postgres inventory
createdb -U postgres inventory_test
psql -v ON_ERROR_STOP=1 -U postgres -d inventory -f schema.sql
export DB_USER=postgres
read -r -s DB_PASSWORD
export DB_PASSWORD
./mvnw spring-boot:run
```

After `read`, type your local PostgreSQL password and press Enter; characters do not echo. Replace `postgres` with your database role if needed. Do not run the seed script over a database that already has those tables. On Windows, set `DB_USER` and `DB_PASSWORD` in your IDE run configuration or shell, and use `mvnw.cmd`.

In a second terminal, run `curl -i http://localhost:8080/api/products/2`. Expect `200` and `Blue Ball Pen (box of 50)` with `supplierId: 1` and `supplierName: Sharma Stationers`.

Other requests: `/api/products?page=0&size=2&sort=price`, `/api/products/category/ELECTRONICS`, `/api/products/low-stock?below=20`, `/api/products/search?text=pen`.

Run `./mvnw test` to check the Spring context against the separate test database. Do not point the test profile at a database you want to keep: it creates and drops tables.
