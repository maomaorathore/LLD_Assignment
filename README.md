# Book Database Management System

A command-line Java application designed to manage and analyze bestselling book data from Amazon's top 50 books collection spanning 2009-2019. This system offers comprehensive search and data exploration functionalities through an interactive console interface.

## 🔍 Core Functionality

This system offers six primary data query options:

1. **Author Book Count** - Calculate the number of books written by any given author
2. **Author Listing** - View complete list of all authors in the database
3. **Author Book Collection** - Retrieve all titles authored by a specified writer
4. **Rating-Based Search** - Filter books by specific user rating values
5. **Author Price Catalog** - Display book titles with corresponding prices for selected authors
6. **Full Database View** - Show comprehensive details for all entries (displays first 50 records)

## 📊 Data Information

- **Dataset File**: `bestsellers with categories.csv`
- **Original Source**: [Amazon Top 50 Bestselling Books 2009-2019 (Kaggle)](https://www.kaggle.com/sootersaalu/amazon-top-50-bestselling-books-2009-2019)
- **Data Columns**: Book Title, Author Name, User Rating, Review Count, Price, Publication Year, Genre Category

## ⚡ Getting Started

### System Requirements
- Java Development Kit 8+
- Command Line Interface

### Execution Instructions

1. **Compile the source files:**
   ```bash
   javac *.java
   ```

2. **Execute with included dataset:**
   ```bash
   java Main
   ```

3. **Execute with external CSV:**
   ```bash
   java Main /path/to/custom/dataset.csv
   ```

## 🏗️ Code Organization

```
├── Main.java           # Program launcher and console interface
├── Book.java           # Data structure for book information
├── BookService.java    # Core business operations and queries
├── DatasetReader.java  # File input handling and data parsing
└── bestsellers with categories.csv  # Primary data source
```

## 🖥️ Interactive Demo

```
Dataset loaded: 550 records
Select operation:
1. Total number of books by an author
2. List all authors
3. Names of all the books by an author
4. Books with a given user rating
5. Names and prices of all books by an author
6. Print details of all books (first 50)
0. Exit

> 1
Enter author name:
> Stephen King
3

Press Enter to continue...
```

## 🏛️ System Design

- **Data Model**: `Book.java` - Encapsulates book information and attributes
- **Business Layer**: `BookService.java` - Contains search algorithms and data processing
- **Data Layer**: `DatasetReader.java` - Manages file I/O and CSV interpretation
- **User Interface**: `Main.java` - Handles user input and display formatting

## ⚙️ Technical Specifications

- **Java Runtime**: Version 8 or newer required
- **Memory Usage**: Low footprint (entire dataset loaded into RAM)
- **Disk Space**: Approximately 50KB for data file
