pipeline {
    agent any

    environment {
        SUPPORT_EMAIL = 'devops-alerts@example.com'
    }

    stages {
        stage('Build & Test') {
            steps {
                echo 'Running build and tests...'
                // Simulate a build step
                sh 'echo "Build successful"'
            }
        }
    }

    post {
        failure {
            script {
                emailext(
                    to: "${env.SUPPORT_EMAIL}",
                    subject: "FAILED: Job '${env.JOB_NAME} [Build #${env.BUILD_NUMBER}]'",
                    body: """
                    <p>FAILED: Job '${env.JOB_NAME} [Build #${env.BUILD_NUMBER}]'</p>
                    <p>Check console output at <a href='${env.BUILD_URL}'>${env.BUILD_URL}</a></p>
                    """,
                    mimeType: 'text/html'
                )
            }
        }
    }
}
