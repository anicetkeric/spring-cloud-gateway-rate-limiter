# Rate Limiting with Spring Cloud Gateway and Redis

This project demonstrates how to implement distributed rate limiting using Spring Cloud Gateway and Redis. The gateway acts as an API entry point and enforces request limits to protect downstream services from overload, abuse, and traffic spikes.

The rate limiting mechanism is based on the token bucket algorithm, backed by Redis to ensure consistency across multiple gateway instances.

## Prerequisites

Make sure the following tools are installed before running the project:

- Java 21
- Maven 3.6.3 or later
- Spring Boot 4
- Redis (local or remote instance)

  
## Run Locally

Clone the project

```bash
  git clone https://github.com/anicetkeric/spring-cloud-gateway-rate-limiter.git
```

## Documentation

[Medium Story](https://boottechnologies-ci.medium.com/rate-limiting-with-spring-cloud-gateway-and-redis-30ff7ba1a668)

## Authors

👤 **anicetkeric**

* Website: https://medium.com/@boottechnologies-ci
* Twitter: [@AnicetKEric](https://twitter.com/AnicetKEric)
* Github: [@anicetkeric](https://github.com/anicetkeric)
* LinkedIn: [@eric-anicet-kouame](https://linkedin.com/in/eric-anicet-kouame-49029577)

## Support
<a href="https://www.buymeacoffee.com/boottechnou" target="_blank"><img src="https://cdn.buymeacoffee.com/buttons/default-orange.png" alt="Buy Me A Coffee" height="41" width="174"></a>
