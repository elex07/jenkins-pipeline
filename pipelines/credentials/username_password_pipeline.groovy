pipeline {
    agent any

    environment {
        CREDENTIALS_ID = 'my-secret-credentials'
    }

    stages {
        stage('Secure Login and Build') {
            steps {
                withCredentials([usernamePassword(credentialsId: "${env.CREDENTIALS_ID}",
                                                  usernameVariable: 'DB_USER',
                                                  passwordVariable: 'DB_PASS')]) {
                    sh '''
                        echo "Connecting to database as user: ${DB_USER}"
                        # Password is securely masked in logs and available via ${DB_PASS}
                        ./deploy.sh --username "${DB_USER}" --password "${DB_PASS}"
                    '''
                }
            }
        }
    }

    post {
        always {
            cleanWs()
        }
    }
}
