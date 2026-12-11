pipeline {
    agent any

    environment {
        GIT_REPO_URL = 'git@github.com:your-organization/your-repository.git'
        CREDENTIALS_ID = 'your-ssh-private-key-credential-id'
    }

    stages {
        stage('Checkout Code') {
            steps {
                git branch: 'main',
                    credentialsId: "${env.CREDENTIALS_ID}",
                    url: "${env.GIT_REPO_URL}"
            }
        }

        stage('Build and Test') {
            steps {
                echo 'Building and testing application...'
                sh 'make test'
            }
        }
    }

    post {
        always {
            cleanWs()
        }
    }
}
