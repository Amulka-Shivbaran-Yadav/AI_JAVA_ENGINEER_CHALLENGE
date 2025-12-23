# Deel AI Java Engineer Challenge

## Overview

This project is a **proof-of-concept Java application** built as part of the **Deel AI Java Engineer Challenge**.
It demonstrates how AI-inspired techniques can be used to:

* Match users to transactions based on transaction descriptions
* Find semantically similar transactions using text embeddings
* Showcase how such a system can be evolved for production use

The application is implemented using **Java 17** and **Spring Boot**, with lightweight text-processing techniques suitable for a safe POC.

---

## Tech Stack

* Java 17
* Spring Boot
* REST APIs
* Apache Commons CSV
* Apache Commons Text (String similarity)
* CSV files used as an in-memory database

---

## How to Run the Project

1. Open the project in **IntelliJ IDEA** or **Spring Tool Suite (STS)**
2. Ensure **Java 17** is installed and configured
3. Run the main class:

   ```
   DeelApplication.java
   ```
4. Open your browser and visit:

   ```
   http://localhost:8080
   ```

---

## API Endpoints

### Task 1 – Match Users with Transactions

```
GET /api/match/{transactionId}

OR 

Open Browser
http://localhost:8080/api/match/1

Example Output
{
  "users": [
    { "id": 3, "match_metric": 0.92 }
  ],
  "total_number_of_matches": 1
}
```

Returns users that best match a transaction description using fuzzy string matching.

---

### Task 2 – Semantic Transaction Search

```
GET /api/similar-transactions?text=salary payment  

OR 

Open Browser
http://localhost:8080/api/semantic?text=salary from deel

Example Output
{
  "transactions": [
    { "id": 2, "embedding": 0.88 },
    { "id": 5, "embedding": 0.79 }
  ],
  "total_number_of_tokens_used": 3
}
```

Returns transactions with similar semantic meaning using mock text embeddings.

---

## Limitations

* CSV files are used instead of a persistent database
* Mock embeddings are used instead of real LLM-based embeddings
* Designed strictly for **proof-of-concept purposes**

---

## Production Improvements (Task 3)

* Integrate real embeddings (OpenAI / HuggingFace)
* Replace CSV storage with PostgreSQL or MySQL
* Add caching using Redis
* Secure APIs using JWT or OAuth2
* Improve scalability and observability

---

## Notes

This project focuses on **clarity, simplicity, and extensibility**, demonstrating core concepts rather than production-scale optimization.
