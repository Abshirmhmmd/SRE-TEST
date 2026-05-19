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