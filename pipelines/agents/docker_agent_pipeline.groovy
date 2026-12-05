pipeline {
    agent {
        docker {
            image 'maven:3.8.6-openjdk-11'
            args '-v maven-repo:/root/.m2'
        }
    }
    
    environment {
        APP_VERSION = '1.0.0'
    }
    
    stages {
        stage('Check Environment') {
            steps {
                sh 'java -version'
                sh 'mvn -version'
            }
        }
        
        stage('Build and Test') {
            steps {
                sh 'mvn clean package'
            }
        }
        
        stage('Archive Artifacts') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
    }
    
    post {
        always {
            cleanWs()
        }
        success {
            echo 'Pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Please check the logs.'
        }
    }
}
