# Akulaku SRE Technical Test

## Stack
- Spring Boot
- Docker
- Kubernetes
- Jenkins
- Maven

## Features
- CI/CD Pipeline
- Kubernetes Deployment
- Health Check
- Readiness Probe
- Liveness Probe

# Jenkins Pipeline Stages

The CI/CD pipeline contains the following stages:

1. Clone Repository
2. Maven Build
3. Docker Build
4. Docker Login
5. Push Docker Image to DockerHub
6. Update Kubernetes Manifest
7. Kubernetes Deployment
8. Deployment Verification
9. Cleanup Docker Images

# DockerHub
Docker image is automatically tagged using Jenkins build number.
Example:
```text
abshir11/akulaku-sre:1
abshir11/akulaku-sre:2
abshir11/akulaku-sre:3
```

# Kubernetes Features
This deployment includes:
- Namespace Isolation
- NodePort Service
- Readiness Probe
- Liveness Probe
- Resource Requests & Limits
- Rolling Update Deployment


## Run Application

### Build
mvn clean package

### Docker Build
docker build -t akulaku-sre:test .

### Kubernetes Deploy
kubectl apply -f k8s/

### Verify
kubectl get pods -n akulaku
kubectl get svc -n akulaku

### Access
http://localhost:30080


# CI/CD Result
The pipeline automatically:
- Builds the application
- Builds Docker image
- Pushes image to DockerHub
- Deploys to Kubernetes
- Verifies deployment status

# Author
Abshir Muhammad Hammam