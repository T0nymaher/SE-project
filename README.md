# Food Ordering System

A scalable full-stack food ordering platform built using Java Spring Boot and Microservices Architecture.

## Features

* User authentication
* Restaurant & menu management
* Order processing
* Payment handling
* Delivery tracking
* API Gateway routing
* Kafka event communication
* Dockerized services

## Tech Stack

* Java
* Spring Boot
* REST APIs
* Microservices
* Apache Kafka
* Docker & Docker Compose
* SQL Server
* Hibernate / JPA
* Maven

## Architecture

The system is divided into independent microservices:

* User Service
* Restaurant Service
* Order Service
* Payment Service
* Delivery Service
* API Gateway

Services communicate using REST APIs and Kafka events.

## Kafka Events

Implemented event-driven communication between services:

* PaymentCompletedEvent
* Delivery processing events

## Additional Documents

This repository also includes:

* SRS Documentation
* UML Diagrams
* System Design Diagrams

## Run Project

```bash
docker-compose up --build
```

## Skills Demonstrated

* Backend Development
* Distributed Systems
* Event-Driven Architecture
* Docker Containerization
* REST API Design
* Team Collaboration
* Software Engineering Practices
