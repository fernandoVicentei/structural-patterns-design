# Structural Design Patterns – Java

## Overview

This project contains practical implementations of Structural Design Patterns in Java.

The objective is to understand how these patterns organize classes and objects to build flexible, maintainable, and reusable software architectures.

## Implemented Patterns

### 1. Adapter

Allows incompatible interfaces to work together by converting an existing interface into one expected by the application.

**Key concepts:**
- Interface compatibility
- Composition and delegation
- Dependency Injection
- Polymorphism
- Loose coupling

**Practice:** Integration of an external payment service through a common payment interface.

### 2. Decorator

Allows additional responsibilities to be added to objects dynamically without modifying their original classes.

**Key concepts:**
- Composition
- Delegation
- Inheritance
- Polymorphism
- Open/Closed Principle (OCP)

**Practice:** Dynamic addition of coffee ingredients, such as milk and chocolate, with automatic cost calculation.

## Project Structure

```text
structural-patterns/
├── .gitignore
├── refactor-apply-adapter-pattern/
│   ├── src/
│   └── README.md
└── refactor-apply-decorator-pattern/
    ├── src/
    └── README.md
```

## Technologies

- Java 25
- Maven
- JUnit 5
- Mockito

## Testing

Each practice includes unit tests to validate its implementation and expected behavior.

Run the tests from the corresponding practice directory:

```bash
mvn clean test
```

## Objective

Learn and apply Structural Design Patterns through practical Java exercises, understanding their purpose, implementation, advantages, and design trade-offs.