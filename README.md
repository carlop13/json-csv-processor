# Back End in Java for Information Processing

This repository contains the solution for the "Back End in Java for Information Processing" challenge. The goal of this project is to create a Java application that automates the process of reading scientific production data from JSON files and consolidating it into a single CSV report.

This project was developed as part of Sprint 2.

## 📚 Content Description

*   `/src/main/java/`: Contains the main source code of the application.
    *   `Publication.java`: POJO class representing a single data record.
    *   `JsonReader.java`: Class responsible for reading and parsing JSON files.
    *   `CsvWriter.java`: Class responsible for writing data to a CSV file.
    *   `App.java`: The main entry point of the application that orchestrates the workflow.
*   `/src/test/java/`: Contains unit tests for the application.
*   `pom.xml`: The Maven project configuration file, including all dependencies.
*   `/data/`: Contains sample input JSON files.
*   `/output/`: The default directory where the generated CSV report is saved.

## ⚙️ How to Run the Project

### Prerequisites

*   Java Development Kit (JDK) 11 or higher.
*   Apache Maven.
*   An IDE like IntelliJ IDEA or VS Code (recommended).

### Steps to Run

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/carlop13/json-csv-processor.git
    cd java-information-processing
    ```

2.  **Build the project with Maven:**
    This will download all necessary dependencies.
    ```bash
    mvn clean install
    ```

3.  **Run the application from your IDE:**
    *   Open the project in IntelliJ IDEA.
    *   Navigate to the `src/main/java/com/org.example.processor/processor/App.java` file.
    *   Right-click on the file and select "Run 'Main.main()'".

4.  **Verify the output:**
    *   After running, a new file named `report.csv` will be created in the `output/` directory. You can open this file with any spreadsheet program to see the result.
