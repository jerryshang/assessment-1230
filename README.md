# Weather app for assessment

## Project

```shell
mise trust
./gradlew clean build
```

## Todos

- add instrument tests
- add spotless and ktlint for better ci/cd

## Background
Design and implement a weather application that fetches weather data from a network API (using a mock API implementation) with the following requirements. The test should be completed within 4 hours.

#### Requirements:

1. The application UI must include:
  - A refresh button to fetch and display the latest weather information.
  - A network toggle switch to simulate network failure scenarios. When the toggle is ON, all network requests for weather data should fail to simulate a network issue; when OFF, requests should succeed.

2. When the refresh button is clicked, the application must call a mock API to fetch the current weather information.
3. The weather information returned by the mock API should include:
  - Temperature (°C), displayed as an integer, e.g., "23°C" or "23.5°C"
  - Weather condition, displayed as a clear text label (e.g., "Sunny", "Cloudy", "Rainy")
  - Humidity, displayed as a percentage with the % sign, e.g., "56%"
  - Wind speed, displayed in km/h with the unit, e.g., "12 km/h"
  - Timestamp, displayed in the format "YYYY/MM/DD HH:mm:ss", e.g., "2025/01/01 14:00:30"
3. Generate random test data to mock the network API responses.
4. Implement proper error handling for network issues.
5. Your design should follow good software engineering principles, such as separation of concerns, testability, and maintainability.
6. Unit tests are required to ensure code quality. Tests should cover all core functions. Aim for high code coverage and include both positive and negative test scenarios.
