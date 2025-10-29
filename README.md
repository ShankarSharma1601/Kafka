# 🧩 Kafka + Spring Boot 🚀

![Java](https://img.shields.io/badge/Java-17+-red?logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?logo=springboot)
![Kafka](https://img.shields.io/badge/Apache%20Kafka-Event%20Streaming-black?logo=apachekafka)


> 📚 A lightweight project to learn and implement **Apache Kafka** with **Spring Boot**, covering both **Producer** and **Consumer** components.

---

## ⚙️ Overview

This project demonstrates:
- 📤 Sending messages to Kafka (**Producer**)
- 📥 Receiving messages from Kafka (**Consumer**)
- 🧠 Understanding Kafka architecture — Topics, Brokers, and Partitions
- 🔗 Integrating Kafka seamlessly with **Spring Boot** using `Spring Kafka`

---

## 🧠 Key Learnings

✅ Kafka message flow → *Producer → Topic → Consumer*  
✅ Configuring Kafka in `application.yml`  
✅ Using `KafkaTemplate` & `@KafkaListener`  
✅ Handling serialization, deserialization, and consumer groups  

---

## 🛠️ Tech Stack

| Tool | Description |
|------|--------------|
| ☕ **Java 17+** | Programming Language |
| 🌱 **Spring Boot 3.x** | Backend Framework |
| 📨 **Apache Kafka** | Message Broker |
| 🧰 **Spring Kafka** | Integration Layer |
| 🐳 **Docker** | For running Kafka locally (optional) |

---

## 🏗️ Kafka Architecture

```mermaid
graph LR
A[📦 Producer Application] -->|Send Message| B[(💬 Kafka Topic)]
B -->|Stored in Partition| C1[🧩 Partition 0]
B -->|Stored in Partition| C2[🧩 Partition 1]
C1 --> D[📥 Consumer Group]
C2 --> D
D -->|Consume Message| E[⚙️ Spring Boot Consumer Service]


