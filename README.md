# Smart Home Device Controller
## Project Description
This project is a Java-based Smart Home Device Controller developed using Object-Oriented Programming (OOP) concepts.

The system simulates smart home devices such as:
- Light
- Fan
- AC

Each device can:
- Turn ON
- Turn OFF
- Display Status

Additional features include:
- Fan Speed Control
- AC Temperature Control

# Concepts Used

    ## Abstraction
    Implemented using an abstract class `Device`.
    
    ## Inheritance
    Child classes inherit common properties and methods from the `Device` class.
    
    ## Method Overriding
    Each device overrides methods according to its own behavior.

---

# Technologies Used
- Java
- Object-Oriented Programming (OOP)

# Classes Used
    
    ## Device (Abstract Class)
    Contains abstract methods:
    - turnOn()
    - turnOff()
    - showStatus()
    
    ## Light Class
    Controls light operations.
    
    ## Fan Class
    Controls:
    - ON/OFF
    - Speed Levels
    - Status Display
    
    ## AC Class
    Controls:
    - ON/OFF
    - Temperature
    - Status Display


# How to Run the Project

## Step 1: Compile the Program
    javac SmartHomeController.java
## Step 2: Run the Program
    java SmartHomeController

# Sample Output
    
    Light is ON
    Light Status: ON
    Light is OFF
    
    Fan Speed set to 3
    Fan is ON
    Fan Status: ON
    Fan Speed: 3
    Fan is OFF
    
    AC Temperature set to 24°C
    AC is ON
    AC Status: ON
    Temperature: 24°C
    AC is OFF

# Features
- Smart Home Device Simulation
- Real-world OOP Implementation
- Abstraction Example
- Method Overriding Example
- Easy to Understand for Beginners

# Learning Outcomes
By completing this project, you will learn:
- Abstract Classes
- Inheritance
- Method Overriding
- Java OOP Design
- Real-world System Modeling
