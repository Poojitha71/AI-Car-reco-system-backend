# AI Car Recommendation System - Backend

## Overview

This Spring Boot application provides a car recommendation API that helps users shortlist cars based on their preferences.

The system evaluates available cars using a weighted scoring algorithm and returns recommendations ranked by relevance.

## Tech Stack

- Java 21
- Spring Boot
- Jackson
- Maven
- Swagger / OpenAPI

## Features

- Load car inventory from JSON file
- REST API for recommendations
- Preference-based scoring engine
- Swagger API documentation
- CORS support for React frontend

## Project Structure

src/main/java
├── controller
├── service
├── repository
├── model
└── config

src/main/resources
└── cars.json

## Recommendation Scoring

| Criteria | Points |
|-----------|---------|
| Budget Match | 40 |
| Fuel Type Match | 20 |
| Transmission Match | 10 |
| Seating Capacity Match | 10 |

Priority-based scoring:

- Mileage → + mileage value
- Safety → + safetyRating × 10
- Performance → +15

## Running the Application

### Clone Repository

```bash
git clone <repository-url>
