# CST-323 Comments Application

This Spring Boot application demonstrates an automated CI/CD pipeline using GitHub Actions, Maven, Docker, GitHub Container Registry, and Render.

## CI/CD Pipeline

- Pull requests to main automatically build and test the application.
- Successful pushes to main build and publish a Docker image to GHCR.
- Render automatically deploys the updated image through a deploy hook.
- Failed tests prevent the application from being deployed.

## Application Versions

- v1: Structured comments table
- v2: Improved CSS styling
- v3: Comment timestamps
- v4: Author filtering and comment summary