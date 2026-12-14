pipeline {
    agent any

    environment {
        SLACK_CHANNEL = '#ci-cd-notifications'
        SLACK_CREDENTIALS_ID = 'slack-token-secret'
    }

    stages {
        stage('Build') {
            steps {
                echo 'Building the application...'
                // sh 'mvn clean package'
            }
        }

        stage('Test') {
            steps {
                echo 'Running tests...'
                // sh 'mvn test'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploying to environment...'
                // sh 'ansible-playbook deploy.yml'
            }
        }
    }

    post {
        success {
            slackSend(
                channel: "${env.SLACK_CHANNEL}",
                credentialId: "${env.SLACK_CREDENTIALS_ID}",
                color: 'good',
                message: "SUCCESS: Job '${env.JOB_NAME} [${env.BUILD_NUMBER}]' completed successfully. (<${env.BUILD_URL}|Open Build>)"
            )
        }
        failure {
            slackSend(
                channel: "${env.SLACK_CHANNEL}",
                credentialId: "${env.SLACK_CREDENTIALS_ID}",
                color: 'danger',
                message: "FAILURE: Job '${env.JOB_NAME} [${env.BUILD_NUMBER}]' has failed. (<${env.BUILD_URL}|Open Build>)"
            )
        }
        unstable {
            slackSend(
                channel: "${env.SLACK_CHANNEL}",
                credentialId: "${env.SLACK_CREDENTIALS_ID}",
                color: 'warning',
                message: "UNSTABLE: Job '${env.JOB_NAME} [${env.BUILD_NUMBER}]' is unstable. (<${env.BUILD_URL}|Open Build>)"
            )
        }
        aborted {
            slackSend(
                channel: "${env.SLACK_CHANNEL}",
                credentialId: "${env.SLACK_CREDENTIALS_ID}",
                color: '#439FE0',
                message: "ABORTED: Job '${env.JOB_NAME} [${env.BUILD_NUMBER}]' was aborted. (<${env.BUILD_URL}|Open Build>)"
            )
        }
    }
}
