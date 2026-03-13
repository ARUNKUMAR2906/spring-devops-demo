# spring-devops-demo

This repo is a local DevOps lab:

- `user-service/`: Spring Boot API
- `user-service-chart/`: Helm chart for Kubernetes deployment
- `Jenkinsfile`: CI/CD pipeline for Jenkins

## Flow

1. Build the Spring Boot app with Maven
2. Package it as a Docker image
3. Load the image into a local `kind` cluster
4. Deploy or upgrade the app with Helm

## Local run

```bash
cd user-service
./mvnw clean package
docker build -t user-service:latest .
kind load docker-image user-service:latest
helm upgrade --install user-service ../user-service-chart
kubectl port-forward service/user-service 8083:80
```

Then open `http://localhost:8083`.

## Jenkins container requirements

If Jenkins runs in Docker, the container needs:

- Docker CLI and `/var/run/docker.sock`
- `kind`
- `kubectl`
- `helm`
- kubeconfig mounted or copied to `/var/jenkins_home/.kube/config`

The kubeconfig used inside Jenkins must not point to `127.0.0.1`; use a host reachable from the Jenkins container such as `host.docker.internal` for the kind API server.
