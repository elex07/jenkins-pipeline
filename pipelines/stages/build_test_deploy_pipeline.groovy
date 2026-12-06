pipeline {
    agent any

    environment {
        APP_NAME = 'my-application'
        DOCKER_CREDENTIALS_ID = 'docker-hub-credentials'
        KUBE_CREDENTIALS_ID = 'kubeconfig-credentials'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/example/my-repo.git'
            }
        }

        stage('Build') {
            steps {
                echo "Building the ${env.APP_NAME}..."
                sh 'mvn clean compile -DskipTests'
            }
        }

        stage('Unit Test') {
            steps {
                echo "Running unit tests..."
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                echo "Packaging the application..."
                sh 'mvn package -DskipTests'
            }
        }

        stage('Deploy to Staging') {
            steps {
                withCredentials([usernamePassword(credentialsId: "${env.DOCKER_CREDENTIALS_ID}",
                                                  usernameVariable: 'DOCKER_USER',
                                                  passwordVariable: 'DOCKER_PASS')]) {
                    sh 'echo "Logging in to Docker Hub..."'
                    // sh 'docker login -u $DOCKER_USER -p $DOCKER_PASS'
                    // sh 'docker build -t my-org/my-app:${BUILD_NUMBER} .'
                    // sh 'docker push my-org/my-app:${BUILD_NUMBER}'
                }

                withKubeConfig(credentialsId: "${env.KUBE_CREDENTIALS_ID}",
                               namespace: 'staging') {
                    echo "Deploying to Kubernetes Staging..."
                    // sh 'kubectl set image deployment/my-app my-app=my-org/my-app:${BUILD_NUMBER}'
                }
            }
        }
    }

    post {
        success {
            echo "Pipeline completed successfully!"
        }
        failure {
            echo "Pipeline failed. Please check the logs."
        }
    }
}
