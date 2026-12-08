# DGCA Pariksha Demo – Kubernetes 3-Tier Application

A containerized Candidate Registration application deployed on Kubernetes using a 3-tier architecture.

## Architecture

Browser → Frontend (Nginx) → Backend (Spring Boot) → MySQL Database

## Technology Stack

- Frontend: HTML, CSS, JavaScript, Nginx
- Backend: Java 21, Spring Boot
- Database: MySQL 8.0
- ORM: Spring Data JPA / Hibernate
- Containerization: Docker
- Orchestration: Kubernetes
- Local Kubernetes Environment: Minikube
- Storage: PersistentVolumeClaim (PVC)

## Project Features

- Candidate registration through a web interface
- REST API using Spring Boot
- Candidate data persistence using MySQL
- Dockerized frontend and backend
- Kubernetes Deployments and Services
- Internal communication using ClusterIP Services
- MySQL persistent storage using PVC
- Kubernetes Secret references for database credentials

## Project Structure

```text
dgca-pariksha-demo/
├── backend/
│   └── pariksha-backend/
│       └── pariksha-backend/
├── database/
│   ├── mysql-deployment.yaml
│   ├── mysql-pvc.yaml
│   └── mysql-service.yaml
├── frontend/
│   ├── Dockerfile
│   ├── index.html
│   ├── style.css
│   ├── app.js
│   └── nginx.conf
├── kubernetes/
│   ├── deployment.yaml
│   ├── service.yaml
│   ├── frontend-deployment.yaml
│   └── frontend-service.yaml
└── README.md
```

## Kubernetes Deployment

The application runs on a Minikube multi-node cluster.

### Database

- MySQL runs inside a Kubernetes Pod.
- Database is exposed internally using ClusterIP Service.
- PersistentVolumeClaim provides persistent storage.
- Credentials are referenced through Kubernetes Secrets.

### Backend

- Spring Boot application runs in Kubernetes Deployment.
- Two backend replicas are configured.
- Spring Data JPA handles database persistence.

### Frontend

- Nginx serves the frontend.
- Two frontend replicas are configured.
- Nginx reverse-proxies API requests to the backend Service.

## Learning Outcomes

- Docker image creation and management
- Kubernetes Pods, Deployments and Services
- Multi-tier application deployment
- Kubernetes networking and service discovery
- PersistentVolume and PersistentVolumeClaim
- Kubernetes Secrets
- Spring Boot and MySQL integration
- Application deployment and troubleshooting

## Security Note

Database credentials and actual Secret values are not included in this repository. Create Kubernetes Secrets separately before deploying the application.

## Disclaimer

This is a demonstration and learning project. It is not an official DGCA application or production system.
