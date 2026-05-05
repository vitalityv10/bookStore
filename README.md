🍊 BookStore — Online Book Catalog
BookStore is a web application for managing a book catalog, developed as a university coursework project. The system allows users to browse a collection of books and filter them by categories, while providing administrators with a full suite of tools to manage content through a secure admin panel.

🚀 Key Features
For Users:
Catalog with Pagination: Browse books in sets of 6 per page for optimal loading speed.

Flexible Search: Search for books by title or author.

Category Filtering: Sort books by genres such as Programming, Classics, Fantasy, and more.

Details Page: View comprehensive information about a book, including description, language, publisher, and price.

Firebase Authentication: Secure login and registration powered by Google Firebase.

For Administrators (Role: ADMIN):
Add Books: A dedicated form to input new titles into the database.

Edit Content: Ability to update any information for existing books.

Delete Books: Quick removal of books from the catalog using AJAX-based requests.

Secure Access: Built-in security filters that restrict administrative functions to authorized users only.

🛠 Tech Stack
Backend: Java (Jakarta EE), Servlets.

Database: PostgreSQL.

ORM: Hibernate (JPA) for seamless database interaction.

Frontend: Freemarker (FTL) — a template engine for dynamic page rendering.

Styling: Bootstrap 5 for a modern, responsive design.

Auth: Firebase Auth for managing users and sessions.

Build Tool: Maven.

📦 Installation & Setup
Clone the repository:

git clone https://github.com/vintoniak/bookstore.git
Configure the database:
Create a PostgreSQL database and update the connection settings in the hibernate.cfg.xml file.

Setup Firebase:
Add your Firebase project keys to the FirebaseConfig.java utility.

Build the project:

Bash
mvn clean package
Deploy:
Run the generated .war file on a server like Apache Tomcat (version 10.1.8 recommended).

📂 Project Structure
com.vintoniak.controller — Servlets handling HTTP requests (BookServlet, AdminBookServlet, UserServlet).

com.vintoniak.dao — Data Access Object layer using a Generic DAO pattern.

com.vintoniak.service — Business logic implementation.

com.vintoniak.filter — Security and data model filters (ViewModelFilter, AdminFilter).

webapp/static — Static assets including book cover images, CSS, and JS files.

Developer: Vitalii Vintoniak, Student at IFNTUNG (Software Engineering Department).
