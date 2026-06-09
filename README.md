# Hibernate Practice Project

This repository contains examples and practice code for learning Hibernate ORM with Java and Maven.

## Topics Covered

* **Basic CRUD Operations**: Creating, Reading, Updating, and Deleting entities using Hibernate.
* **Entity Mappings**:
  * One-to-One mapping (`Answer`, `Question`)
  * One-to-Many mapping (`Department`, `Student`, `Subject`)
  * Many-to-Many mapping (`Employee`, `Project`)
* **Hibernate Lifecycle & States**: Examples on Transient, Persistent, Detached, and Removed entity states (`HibernateState`).
* **Advanced Concepts**: Fetch types (Lazy/Eager), Cascading, Embeddable objects, and the Criteria API.

## Project Structure

A standard Maven project architecture with `.java` source files in `src/main/java/org/example/` and configuration in `src/main/resources/hibernate.cfg.xml`.

## Prerequisites

- Java JDK 8+
- Maven
- Configured Database (update `hibernate.cfg.xml` with your local database credentials)
