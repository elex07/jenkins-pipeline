pipeline {
    agent any

    environment {
        API_TOKEN = credentials('my-secret-api-token-id')
    }

    stages {
        stage('Build') {
            steps {
                echo 'Building the application...'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deploying using the secret API token...'
                sh '''
                    echo "Using API token for deployment..."
                    # The API_TOKEN environment variable is securely available here
                    # curl -H "Authorization: Bearer $API_TOKEN" https://api.example.com/deploy
                '''
            }
        }
    }

    post {
        always {
            cleanWs()
        }
    }
}
