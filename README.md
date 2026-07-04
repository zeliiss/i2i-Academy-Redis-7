# Redis  Project

This project was created for the i2i Systems Summer Internship program.This project connects to a local Redis instance using Jedis, inserts 10,000 dummy Person objects, and retrieves them back to verify the data.

## Technologies Used
- Java 21
- Maven
- Jedis (Redis client)
- Gson (JSON serialization)
- Redis (Docker container)
- RedisInsight (GUI for Redis)

## Project Structure
src/main/java/com/zls/
- Person.java
- RedisPersonTest.java

## What the Program Does
1. Connects to Redis running on localhost:6379
2. Creates 10,000 Person objects (id, name, age) in a loop
3. Inserts them into Redis as JSON strings
4. Retrieves all 10,000 objects back from Redis
5. Prints a few sample records to the console to verify correctness

## How to Run

Make sure Redis is running via Docker:
```bash
docker run -d --name local-redis -p 6379:6379 redis:latest
```

Compile the project:
```bash
mvn compile
```

Run the program:
```bash
mvn exec:java -Dexec.mainClass="com.zls.RedisPersonTest"
```

## Verification
Data was also verified using RedisInsight (localhost:5540), confirming that 10,000 keys were successfully stored in Redis.
