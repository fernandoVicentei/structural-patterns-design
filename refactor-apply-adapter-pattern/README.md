# Adapter Design Pattern – Java

## Overview

This project contains a practical implementation of the Adapter Design Pattern in Java.

The Adapter Pattern allows incompatible interfaces to work together by converting an external interface into one expected by the application.

## Implementation

The example integrates an external payment service through a common interface.

**Main components:**
- `PaymentProcessor`: Defines the application's payment interface.
- `ExternalPaymentService`: Represents the external payment service.
- `PaymentAdapter`: Adapts the external service to the application's interface.
- `Main`: Demonstrates how the Adapter is used.

## Key Concepts

- Interface compatibility
- Composition and delegation
- Dependency Injection
- Polymorphism
- Loose coupling

## Testing

JUnit 5 and Mockito are used to verify that the Adapter correctly delegates payment operations to the external service.

Run the tests:

```bash
mvn clean test
```

## Objective

Understand how the Adapter Pattern isolates external interfaces and allows the application to work with different implementations through a common contract.