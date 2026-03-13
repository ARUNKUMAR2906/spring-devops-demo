pipeline {
    agent any

    environment {
        APP_DIR = 'user-service'
        CHART_DIR = 'user-service-chart'
        IMAGE_NAME = 'user-service'
        IMAGE_TAG = 'latest'
        KUBECONFIG = '/var/jenkins_home/.kube/config'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build Application') {
            steps {
                dir("${APP_DIR}") {
                    sh './mvnw clean package'
                }
            }
        }

        stage('Build Docker Image') {
            steps {
                dir("${APP_DIR}") {
                    sh "docker build -t ${IMAGE_NAME}:${IMAGE_TAG} ."
                }
            }
        }

        stage('Load Image to Kind') {
            steps {
                sh "kind load docker-image ${IMAGE_NAME}:${IMAGE_TAG}"
            }
        }

        stage('Deploy with Helm') {
            steps {
                sh """
                    helm upgrade --install user-service ./${CHART_DIR} \
                      --set image.repository=${IMAGE_NAME} \
                      --set image.tag=${IMAGE_TAG}
                """
            }
        }
    }
}
