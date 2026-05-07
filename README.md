# Fashion Store

A premium e-commerce website for men's, women's, and kids' fashion, built with Java (Jakarta Servlets), MySQL, and Vanilla HTML/CSS/JS.

## Features
- **Landing Page**: Public entry point with featured collections.
- **User Authentication**: Secure Login and Registration.
- **Product Catalog**: Dynamic product grid with category filtering (Men, Women, Kids).
- **Product Details**: Detailed view with variant selection (size).
- **Shopping Cart**: Manage items, quantities, and price summaries.
- **Order Management**: Checkout flow with order history and delivery tracking.
- **Premium Design**: Modern, responsive UI with glassmorphism and smooth transitions.

## Tech Stack
- **Frontend**: HTML5, CSS3, JavaScript (Vanilla)
- **Backend**: Java (Jakarta Servlets 6.0)
- **Database**: MySQL 8.0
- **Server**: Apache Tomcat 10.1+
- **Build Tool**: Maven

## Setup Instructions
1. **Database**: Import the provided schema and sample data into your MySQL server.
2. **Configuration**: Update `src/main/java/com/fashionstore/util/DatabaseConfig.java` with your MySQL credentials.
3. **Build**: Run `mvn clean package` to generate the `.war` file.
4. **Deploy**: Copy `target/fashion-store.war` to your Tomcat `webapps` folder.
5. **Run**: Access the application at `http://localhost:8080/fashion-store`.

## Project Structure
- `src/main/java`: Backend Java logic (Servlets, DAO, Models).
- `src/main/webapp`: Frontend assets (HTML, CSS, JS).
- `pom.xml`: Maven dependencies.
