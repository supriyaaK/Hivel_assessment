📌 JSON Data Reader in Java

This project demonstrates how to read and parse JSON files in Java using the org.json library.
It reads input.json, processes the contents, and prints the extracted data to the console.

🚀 Features

Reads data from a .json file

Parses JSON objects and arrays

Extracts fields like id, name, designation, email

Prints values in a clean, formatted way

Simple and beginner-friendly project

📂 Project Structure
Hivel/
│── input.json
│── Main.java
│── README.md   (this file)
└── lib/
    └── json-20240303.jar

🛠️ Requirements

Java (JDK 17+)

VS Code or IntelliJ IDEA (optional)

json-20240303.jar (Download link already given)

📥 How to Download JSON Library

Download from Maven Central:
https://repo1.maven.org/maven2/org/json/json/20240303/json-20240303.jar

Place the file inside your project folder:

Hivel/lib/json-20240303.jar

▶️ How to Compile & Run
1️⃣ Compile
javac -cp ".;lib/json-20240303.jar" Main.java

2️⃣ Run
java -cp ".;lib/json-20240303.jar" Main


✔ Works for Windows
✔ If using Mac/Linux, replace ; with :.

📘 Example input.json
{
  "employees": [
    {
      "id": 1,
      "name": "Usha Rani",
      "designation": "Developer",
      "email": "usha@example.com"
    },
    {
      "id": 2,
      "name": "Chandana",
      "designation": "Tester",
      "email": "chandana@example.com"
    }
  ]
}

🖨️ Example Output
Employee 1:
ID: 1
Name: Usha Rani
Designation: Developer
Email: usha@example.com

Employee 2:
ID: 2
Name: Chandana
Designation: Tester
Email: chandana@example.com

📎 Author

Developed by: Usha Rani C T
Language: Java
Topic: JSON Handling

📄 License

This project is free to use for learning and educational purposes.