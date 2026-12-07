pipeline {
    agent any

    environment {
        DEPLOY_CREDS = credentials('production-deploy-credentials')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test') {
            steps {
                echo "Running build and tests on branch: ${env.BRANCH_NAME}"
                sh 'mvn clean package'
            }
        }

        stage('Deploy to Production') {
            when {
                branch 'main'
            }
            steps {
                echo "Deploying to production because branch is '${env.BRANCH_NAME}'"
                withCredentials([usernamePassword(credentialsId: 'production-deploy-credentials', usernameVariable: 'DEPLOY_USER', passwordVariable: 'DEPLOY_PASS')]) {
                    sh './deploy.sh --user "$DEPLOY_USER" --pass "$DEPLOY_PASS"'
                }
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
