pipeline {
    agent any

    environment {
        IMAGE_NAME = "order-management"
        ACR_NAME = "<your-acr-name>"
        ACR_LOGIN_SERVER = "<your-acr-name>.azurecr.io"
        IMAGE_TAG = "1.0"
    }

    stages {

        stage('Checkout Code') {
            steps {
                git url: 'https://github.com/sushrithanyam/order-management.git', branch: 'main'
            }
        }

        stage('Build with Maven') {
            agent {
                docker {
                    image 'maven:3.9.6-eclipse-temurin-17'
                }
            }
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Run Tests') {
            steps {
                sh 'mvnw test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('sonar-local') {
                    sh '''
                    ./mvnw sonar:sonar \
                    -Dsonar.projectKey=order-management \
                    -Dsonar.host.url=http://host.docker.internal:9000 \
                    -Dsonar.login=$SONAR_TOKEN
                    '''
                }
            }
        }

        stage('Build Docker Image') {
            steps {
                sh "docker build -t $IMAGE_NAME:$IMAGE_TAG ."
            }
        }

        stage('Trivy Scan') {
            steps {
                sh "trivy image $IMAGE_NAME:$IMAGE_TAG"
            }
        }

        stage('Login to ACR') {
            steps {
                sh "az acr login --name $ACR_NAME"
            }
        }

        stage('Tag & Push Image to ACR') {
            steps {
                sh """
                docker tag $IMAGE_NAME:$IMAGE_TAG $ACR_LOGIN_SERVER/$IMAGE_NAME:$IMAGE_TAG
                docker push $ACR_LOGIN_SERVER/$IMAGE_NAME:$IMAGE_TAG
                """
            }
        }

        stage('Deploy to AKS') {
            steps {
                sh """
                az aks get-credentials --resource-group <rg-name> --name <aks-name>
                kubectl apply -f k8s/deployment.yaml
                kubectl apply -f k8s/service.yaml
                """
            }
        }
    }
}