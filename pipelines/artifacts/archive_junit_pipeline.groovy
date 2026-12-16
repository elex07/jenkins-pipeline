pipeline {
    agent any

    environment {
        APP_NAME = 'my-application'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                // Assuming Maven is used; adjust for Gradle, npm, etc.
                sh 'mvn clean test'
            }
        }
    }

    post {
        always {
            // Publish JUnit test results
            junit testResults: '**/target/surefire-reports/*.xml', allowEmptyResults: true

            // Archive build artifacts
            archiveArtifacts artifacts: '**/target/*.jar', fingerprint: true, onlyIfSuccessful: true
        }
        failure {
            echo 'Pipeline failed. Check test results and console output for details.'
        }
    }
}
