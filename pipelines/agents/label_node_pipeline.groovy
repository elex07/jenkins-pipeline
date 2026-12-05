pipeline {
    agent {
        label 'linux-build-agent'
    }

    environment {
        APP_NAME = 'my-linux-app'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Environment Info') {
            steps {
                sh '''
                    echo "Running on node with label: linux-build-agent"
                    uname -a
                    cat /etc/os-release
                '''
            }
        }

        stage('Build') {
            steps {
                sh 'echo "Building ${APP_NAME}..."'
            }
        }

        stage('Test') {
            steps {
                sh 'echo "Running tests..."'
            }
        }
    }

    post {
        always {
            cleanWs()
        }
        success {
            echo 'Pipeline completed successfully.'
        }
        failure {
            echo 'Pipeline failed.'
        }
    }
}
