# Rate Limiting with Spring Cloud Gateway and Redis

This project demonstrates how to implement distributed rate limiting using Spring Cloud Gateway and Redis. The gateway acts as an API entry point and enforces request limits to protect downstream services from overload, abuse, and traffic spikes.

The rate limiting mechanism is based on the token bucket algorithm, backed by Redis to ensure consistency across multiple gateway instances.

## Prerequisites

Make sure the following tools are installed before running the project:

- Java 21
- Maven 3.6.3 or later
- Spring Boot 4
- Redis (local or remote instance)

  
