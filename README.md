# 🤖 AI Conversation Service (Spring Boot)

## 📌 Overview

This project is a **Spring Boot backend service** that simulates an AI-powered conversation system.

It allows users to:

* Send messages via REST API
* Get AI-generated responses (mocked)
* Store conversation history in a database
* Handle failures with retry and fallback mechanisms

---

## 🚀 Features

### ✅ REST API

* Accepts user messages
* Supports multiple users and conversations

### ✅ AI Integration (Mocked LLM)

* Simulates AI response generation
* Includes retry mechanism for failures

### ✅ Persistence

* Stores messages in H2 database
* Maintains conversation history with timestamps

### ✅ Reliability

* Retry logic using Spring Retry
* Fallback response using @Recover
* Simulated delay and failure handling

### ✅ Idempotency

* Prevents duplicate requests using requestId

### ✅ Validation

* Input validation using Jakarta Bean Validation
* Returns proper 400 Bad Request for invalid inputs

### ✅ Logging

* Logs requests, retries, and failures

---

## 🛠 Tech Stack

* Java 21
* Spring Boot 3
* Spring Web
* Spring Data JPA
* H2 Database
* Lombok
* Spring Retry

---

## ▶️ How to Run

### 1. Clone the repository

```bash
git clone <your-repo-url>
cd aiservice
```

### 2. Build the project

```bash
mvn clean install
```

### 3. Run the application

```bash
mvn spring-boot:run
```

---

## 🌐 API Endpoint

### POST `/api/v1/messages`

#### Request:

```json
{
  "userId": "u1",
  "conversationId": "c1",
  "message": "Hello",
  "requestId": "req1"
}
```

#### Response:

```json
{
  "response": "Hello"
}
```

---

## ❌ Validation Example

#### Request:

```json
{
  "userId": "",
  "conversationId": "",
  "message": "",
  "requestId": ""
}
```

#### Response:

```json
{
  "userId": "userId cannot be empty",
  "conversationId": "conversationId cannot be empty",
  "message": "message cannot be empty",
  "requestId": "requestId cannot be empty"
}
```

---

## 🧪 Testing Scenarios

* ✅ Normal request → success response
* 🔁 Duplicate request → no duplicate DB entry
* 💥 Failure → retry triggered
* 🔄 Retry → fallback after max attempts
* ⏱ Delay → timeout simulation
* ❌ Invalid input → 400 error

---

## 🗄 H2 Database

Access:

```
http://localhost:8080/h2-console
```

JDBC URL:

```
jdbc:h2:mem:testdb
```

---

## 🎯 Design Decisions

* Used layered architecture (Controller → Service → Repository)
* Implemented retry using Spring Retry annotations
* Used in-memory DB for simplicity
* Added global exception handling for clean responses
* Used requestId for idempotency

---

## ⚠️ Assumptions

* AI API is mocked (no external API call)
* In-memory DB used (data resets on restart)
* Single-instance deployment

---

## 👨‍💻 Author

D S S Raghavendra
Senior Java Backend Engineer
