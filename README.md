# Advanced Object Oriented Computing Project

**Title:** Items Application Manager  
**Name:** Sean Murphy  
**Student ID:** G00123456  
**Screencast Link:** [https://youtu.be/AbCdEf12345](https://youtu.be/AbCdEf12345)

> 💻 **Open this project in GitHub Codespaces:** on the repository page, click the green **Code** button, choose the **Codespaces** tab, then **Create codespace on `main`**. A ready-to-code cloud environment (with Java and JavaFX) builds automatically from the `.devcontainer` folder — no local install needed.

## Application Function

> **Scope:** what your app does for the *user* — its features and how someone uses it. (Keep code structure for *Application Architecture* and UI design for *JavaFX*.)

Discuss, in detail, what the application does. Add a screenshot of the application **in use** (note: this is a *different* image to the architecture screenshot further down). 

## Running the Application

Provide step by step instructions on how to run your application. Are there any software installs required? 

For example:

1. Open the repository in **GitHub Codespaces**.
2. Open the `Main` class.
3. Click the **Run** icon in the top-right corner.
4. *(add any further steps, and note any software that must be installed)*

## Project Requirements

All requirements live in **one place** — the [**project brief**](project-brief.md). 

See: 
1. Minimum Project Requirements 
2. Minimum Feature Requirements
3. Coding Standards

Make sure you have met every one and documented everything here before you submit.

## Project Requirements Above and Beyond

Discuss any application features or design elements that show you went above and beyond the basic requirements.

## Application Architecture

> **Scope:** the *code* — your classes, their methods, and the data structure(s) (e.g. the `ArrayList`) used to store your objects. (Keep user-facing features for *Application Function* and UI design for *JavaFX*.)

Discuss in detail how the application is structured. List all classes. List their methods and what they do. Discuss what structures are used to store data objects.

Add a screenshot or diagram of the application architecture, e.g. a class diagram (a *different* image to the in-use screenshot above).

## JavaFX

> **Scope:** the *UI design* — layout, navigation, styling, and why you chose them. (Keep what the app does for *Application Function* and the code structure for *Application Architecture*.)

Discuss the GUI design used. Discuss why you chose this design and any features you think make your application stand out.

![alt text](images/javaFX.gif "My App")

## Roadblocks and Unfinished Functionality

Discuss the issues you faced with creating your application. Provide possible solutions to these issues. What would you have done differently if you had to do this again? What did you not get finished?

## Resources

Provide links to resources used:

* [Tutorialspoint](https://www.tutorialspoint.com/java/) - Java Tutorials site I found helpful



MY READ ME: BY AOIFE ADAIR 

# Book Manager

## Student Information

**Student Name:** YOUR NAME

**Student Number:** YOUR STUDENT NUMBER

**Module:** Advanced Object-Oriented Concepts

**Academic Year:** 2026

---

# 1. Project Description

Book Manager is a JavaFX graphical user interface application developed
to manage a collection of books.

The application allows users to add, remove, search, sort, save and
load books.

Each book is represented by a custom `Book` object. Every book has a
unique ISBN which is used as its identifier.

The books are stored in an `ArrayList<Book>` managed by the
`BookManager` class.

The application uses JavaFX for the graphical user interface, the Java
Stream API for searching and processing the collection, and Java
serialization for saving and loading the collection from a file.

---

# 2. Project Features

The application provides the following core operations:

- Load DB
- Add Book
- Delete Book
- Find/Search Book
- Show Total Books
- Save DB
- Quit

The application also includes additional features:

- Search by ISBN
- Search by book title
- Search by author
- Sort books alphabetically by title
- Prevent duplicate ISBN values
- Input validation
- Error handling
- Confirmation before quitting
- JavaFX TableView
- CSS styling
- Serialized database storage

---

# 3. Technologies Used

The project was developed using:

- Java
- JavaFX
- Maven
- Java Collections Framework
- ArrayList
- Java Stream API
- Lambda expressions
- Java serialization
- File I/O
- Git
- GitHub
- GitHub Codespaces

---

# 4. Project Structure

The project uses the following structure:

    aooc-book-manager/
    │
    ├── pom.xml
    ├── README.md
    ├── .gitignore
    │
    ├── resources/
    │   └── styles.css
    │
    └── src/
        └── ie/
            └── atu/
                └── bookmanager/
                    ├── Main.java
                    ├── Book.java
                    └── BookManager.java

---

# 5. Classes

## Main.java

`Main.java` is the main JavaFX application class.

It is responsible for creating and displaying the graphical user
interface.

It contains the controls used by the user, including:

- Text fields
- Buttons
- TableView
- Labels
- Search controls
- Dialog boxes

The Main class connects the GUI controls to the methods in
`BookManager`.

---

## Book.java

`Book.java` defines the custom object used by the application.

Each Book contains:

- ISBN
- Title
- Author
- Publication year
- Genre

The ISBN is the unique identifier for each Book object.

The class implements `Serializable` so Book objects can be stored in
a serialized file.

---

## BookManager.java

`BookManager.java` manages the collection of Book objects.

It contains an:

    ArrayList<Book>

The manager provides methods for:

- Adding books
- Removing books
- Searching books
- Finding books by ISBN
- Counting books
- Sorting books
- Saving books
- Loading books

---

# 6. ArrayList

The application uses an `ArrayList` from the Java Collections
Framework to store the Book objects.

The ArrayList is declared in the BookManager class:

    private ArrayList<Book> books;

When a Book is added, it is stored in this ArrayList.

The ArrayList allows the application to dynamically store and manage
multiple Book objects.

---

# 7. Unique Identifier

Each Book has an ISBN.

The ISBN is used as the unique identifier for each Book object.

Before a new book is added, the application checks whether another
book already has the same ISBN.

This prevents duplicate books from being added to the collection.

---

# 8. Stream API

The Java Stream API is used in the BookManager class.

Streams are used to search and process the ArrayList.

For example, the application searches for books using:

    books.stream()
        .filter(book -> ...)
        .collect(Collectors.toList());

The stream processes the books in the ArrayList and returns books
matching the search criteria.

---

# 9. Lambda Expressions

Lambda expressions are used with the Stream API.

For example:

    book -> book.getIsbn().equalsIgnoreCase(isbn)

This lambda expression is used to compare the ISBN of a Book with the
ISBN supplied by the user.

Lambda expressions are also used when filtering and removing books.

---

# 10. File I/O

The application uses Java File I/O to save and load the collection.

The database file is:

    books.ser

When the user selects Save DB, the BookManager writes the ArrayList
to this file.

When the user selects Load DB, the application reads the file and
restores the ArrayList.

---

# 11. Serialization

Java serialization is used to save the ArrayList of Book objects.

The Book class implements:

    Serializable

The application uses `ObjectOutputStream` to serialize the books.

For example:

    objectOutputStream.writeObject(books);

This saves the ArrayList and its Book objects to `books.ser`.

---

# 12. Deserialization

Deserialization is used when loading the database.

The application uses `ObjectInputStream` to read the serialized
objects.

For example:

    books = (ArrayList<Book>) objectInputStream.readObject();

This restores the saved ArrayList of Book objects.

---

# 13. Exception Handling

Exception handling is used to prevent file and input errors from
crashing the application.

The application handles exceptions including:

- IOException
- FileNotFoundException
- ClassNotFoundException
- NumberFormatException

For example, if the user tries to load a database file that does not
exist, the application displays an error message instead of crashing.

Invalid publication years are also handled using exception handling.

---

# 14. JavaFX GUI

The application uses JavaFX to provide a graphical user interface.

The main window contains:

- Book input fields
- Search field
- Add button
- Delete button
- Find button
- Sort button
- Load DB button
- Save DB button
- Total Books button
- Quit button
- Book TableView
- Status messages

The TableView displays the current collection of books.

---

# 15. Core Operations

## Load DB

Loads the saved Book collection from `books.ser`.

---

## Add Book

Allows the user to enter a new Book.

The user enters:

- ISBN
- Title
- Author
- Publication year
- Genre

The application checks that all fields have been entered and that
the ISBN is unique.

---

## Delete Book

The user enters an ISBN and selects Delete.

The matching Book is removed from the ArrayList.

---

## Find/Search Book

The user can search using:

- ISBN
- Title
- Author

The Stream API is used to filter the collection.

---

## Show Total Books

Displays the number of Book objects currently stored in the
ArrayList.

---

## Save DB

Serializes the ArrayList and saves it to:

    books.ser

---

## Quit

The Quit button displays a confirmation dialog before closing the
application.

---

# 16. Enhanced Features

In addition to the required features, the application includes:

## Sorting

Books can be sorted alphabetically by title.

The application uses a Comparator:

    Comparator.comparing(Book::getTitle)

This provides additional functionality beyond the basic requirements.

## Duplicate ISBN Protection

The application prevents two books with the same ISBN from being
added.

## Input Validation

The application checks that required fields are completed and that
the publication year is a valid number.

## Search

The search function can search multiple Book properties instead of
only the ISBN.

## CSS Styling

A CSS stylesheet is used to improve the appearance of the JavaFX
interface.

---

# 17. Requirements

The following software is required:

- Java JDK 17 or later
- Maven
- Internet connection for the initial Maven dependency download

The project was developed using GitHub Codespaces.

---

# 18. How to Compile

Open the terminal in the project directory.

Run:

    mvn clean compile

If compilation is successful, Maven will display:

    BUILD SUCCESS

---

# 19. How to Run

Run the following command:

    mvn clean javafx:run

The Book Manager JavaFX application should then open.

---

# 20. How to Use the Application

### Adding a Book

Enter the ISBN, title, author, year and genre.

Click:

    Add Book

The new book will appear in the table.

---

### Searching

Enter an ISBN, title or author into the search field.

Click:

    Find

The table will display matching books.

---

### Deleting

Enter the ISBN of the book to delete.

Click:

    Delete

The book will be removed from the collection.

---

### Sorting

Click:

    Sort by Title

The books will be sorted alphabetically by title.

---

### Showing the Total

Click:

    Total Books

The application will display the current number of books.

---

### Saving

Click:

    Save DB

The books will be saved to `books.ser`.

---

### Loading

Click:

    Load DB

The saved books will be loaded from `books.ser`.

---

### Quitting

Click:

    Quit

Confirm the dialog to close the application.

---

# 21. Database File

The application uses:

    books.ser

This file contains the serialized ArrayList of Book objects.

The file is generated when the Save DB operation is used.

---

# 22. Development

The project was developed using GitHub Codespaces.

Git was used throughout development to track changes.

Development was completed through multiple commits rather than
creating the entire project in one commit.

Example commits include:

- Created project structure
- Added Book class
- Added BookManager
- Added ArrayList functionality
- Added Stream API searching
- Added serialization
- Added JavaFX interface
- Added search functionality
- Added sorting
- Added CSS styling
- Added validation
- Completed final testing

---

# 23. Testing

The application was tested by performing the following operations:

- Adding valid books
- Attempting to add duplicate ISBNs
- Searching by ISBN
- Searching by title
- Searching by author
- Deleting books
- Sorting books
- Displaying the total number of books
- Saving the database
- Loading the database
- Attempting to load a missing database
- Entering an invalid publication year
- Quitting the application

---

# 24. Screencast

The screencast demonstrates the application running and includes a
brief code walkthrough.

The screencast demonstrates:

- Adding books
- Searching
- Deleting
- Sorting
- Showing the total
- Saving
- Loading
- JavaFX GUI
- Book class
- BookManager class
- ArrayList
- Stream API
- Lambda expressions
- Serialization

**Screencast:** YOUR YOUTUBE UNLISTED LINK

---

# 25. GitHub Repository

**GitHub Repository:** YOUR GITHUB REPOSITORY LINK

---

# 26. Conclusion

Book Manager provides a simple graphical interface for managing a
collection of books.

The project demonstrates object-oriented programming through the
Book and BookManager classes, collection management through
ArrayList, functional programming through the Stream API and lambda
expressions, and persistent storage through serialization and file
I/O.

The JavaFX interface provides access to all required operations while
additional features such as sorting, validation and CSS styling
provide functionality beyond the minimum requirements.
