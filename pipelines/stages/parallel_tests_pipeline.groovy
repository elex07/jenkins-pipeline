pipeline {
    agent any

    environment {
        APP_ENV = 'test'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Run Tests') {
            parallel {
                stage('Unit Tests') {
                    agent {
                        docker {
                            image 'maven:3.8.6-openjdk-11'
                            args '-v $HOME/.m2:/root/.m2'
                        }
                    }
                    steps {
                        echo 'Running unit tests...'
                        sh 'mvn test -Dtest=*UnitTest'
                    }
                    post {
                        always {
                            junit 'target/surefire-reports/*.xml'
                        }
                    }
                }

                stage('Integration Tests') {
                    agent {
                        docker {
                            image 'maven:3.8.6-openjdk-11'
                            args '-v $HOME/.m2:/root/.m2'
                        }
                    }
                    steps {
                        withCredentials([string(credentialsId: 'db-connection-string', variable: 'DB_URL')]) {
                            echo 'Running integration tests...'
                            sh 'mvn verify -Dtest=*IntegrationTest -Ddb.url=${DB_URL}'
                        }
                    }
                    post {
                        always {
                            junit 'target/failsafe-reports/*.xml'
                        }
                    }
                }
            }
        }
    }

    post {
        always {
            cleanWs()
        }
        failure {
            echo 'Pipeline failed during test execution.'
        }
    }
}
