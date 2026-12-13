pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo 'Building the application...'
            }
        }
        stage('Test') {
            steps {
                echo 'Running tests...'
            }
        }
    }

    post {
        always {
            echo 'This will always run, regardless of the pipeline outcome.'
        }
        success {
            echo 'This runs only if the pipeline succeeds.'
        }
        failure {
            echo 'This runs only if the pipeline fails.'
        }
        cleanup {
            echo 'This runs at the very end of the pipeline, after all other post blocks.'
        }
    }
}
