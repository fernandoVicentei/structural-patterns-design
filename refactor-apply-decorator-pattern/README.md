# Decorator Design Pattern – Java

## Overview

This project contains a practical implementation of the Decorator Design Pattern in Java.

The Decorator Pattern allows new responsibilities to be added to objects dynamically without modifying their original classes.

## Implementation

The example uses a coffee ordering system where additional ingredients can be added dynamically.

**Main components:**
- `Coffee`: Defines the common interface.
- `SimpleCoffee`: Represents the original coffee.
- `CoffeeDecorator`: Abstract base class for decorators.
- `MilkDecorator`: Adds milk to the coffee.
- `ChocolateDecorator`: Adds chocolate to the coffee.
- `Main`: Demonstrates how decorators can be combined.

## Key Concepts

- Composition
- Delegation
- Inheritance
- Polymorphism
- Open/Closed Principle (OCP)
- Dynamic behavior extension

## Testing

JUnit 5 is used to verify individual decorators, combined ingredients, descriptions, and costs.

Run the tests:

```bash
mvn clean test
```

## Objective

Understand how the Decorator Pattern extends object behavior dynamically while maintaining a common interface and avoiding unnecessary class proliferation.