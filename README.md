File Handling in Java – Read, Process & Write Data
📌 Project Description

This project demonstrates file handling in Java by reading data from a text file, processing the content, and writing the results to another file.
The program counts the number of lines and words in the input file and saves the processed output to a new file while handling file-related exceptions.

This project is useful for understanding Java I/O, exception handling, and basic text processing.

🎯 Objectives

Read data from a text file

Process file content (count lines and words)

Write processed data to a new output file

Handle exceptions such as FileNotFoundException and IOException

🛠️ Technologies Used

Java

FileReader & BufferedReader

FileWriter

Exception Handling

Regex (Word Splitting)

🧱 Project Structure
File-Handling-Java
│
├── input.txt
├── output.txt
├── FileProcessor.java
└── README.md

📂 Input File (input.txt)

Sample content:

Java is a powerful programming language.
It is widely used in enterprise applications.
File handling is important in Java.

📄 Output File (output.txt)

Generated content:

File Processing Result
----------------------
Total Lines: 3
Total Words: 20

▶️ How to Run the Project

Clone the repository:

git clone https://github.com/your-username/file-handling-java.git


Navigate to the project directory:

cd file-handling-java


Compile the Java file:

javac FileProcessor.java


Run the program:

java FileProcessor


Check the generated output.txt file.

🧠 Concepts Used

File reading using BufferedReader

File writing using FileWriter

Exception handling with try-catch

Try-with-resources for automatic resource management

String processing using regex (\\s+)

⚠️ Exception Handling

Handles missing file scenarios

Manages I/O errors gracefully

Prevents resource leaks using try-with-resources

🚀 Future Enhancements

Character and paragraph count

User input for file paths

Java NIO implementation

Logging and unit testing

👨‍💻 Author

Vijay babu
Aspiring Java & DevOps Engineer
