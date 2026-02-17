An implementation of the Java Collections Framework (v1.4.2) using the Adapter design pattern. This project utilizes the CLDC 1.1 Hashtable as the adaptee to implement the HMap interface and its related collections (HSet, HCollection). Developed following Test-Driven Development (TDD) principles, ensuring full compliance with J2SE 1.4.2 specifications including view backing and optional operations.



Per compilare:
javac -cp ".;JUnit/junit-4.13.2.jar;JUnit/hamcrest-core-1.3.jar" myAdapter/*.java myTest/*.java

Per eseguire:

java -cp ".;JUnit/junit-4.13.2.jar;JUnit/hamcrest-core-1.3.jar" myTest.TestRunner
