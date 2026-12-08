pipeline {
    agent any

    environment {
        APP_NAME = 'my-web-app'
    }

    stages {
        stage('Checkout') {
            steps {
                echo "Checking out code from repository..."
                // checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                echo "Building application and running tests..."
                // sh 'mvn clean package'
            }
        }

        stage('Deploy to Staging') {
            steps {
                echo "Deploying ${env.APP_NAME} to Staging environment..."
                // sh './deploy.sh staging'
            }
        }

        stage('Production Approval') {
            steps {
                timeout(time: 7, unit: 'DAYS') {
                    input(
                        message: "Do you want to approve deployment of ${env.APP_NAME} to Production?",
                        ok: "Deploy to Production",
                        submitter: "release-engineers,project-leads",
                        parameters: [
                            string(name: 'RELEASE_NOTES', defaultValue: 'Standard release', description: 'Brief description of this release')
                        ]
                    )
                }
            }
        }

        stage('Deploy to Production') {
            steps {
                echo "Deploying ${env.APP_NAME} to Production environment..."
                // sh './deploy.sh production'
            }
        }
    }

    post {
        success {
            echo "Pipeline completed successfully."
        }
        failure {
            echo "Pipeline failed."
        }
    }
}
