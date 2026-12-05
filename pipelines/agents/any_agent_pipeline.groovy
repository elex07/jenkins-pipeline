pipeline {
    agent none

    options {
        timeout(time: 2, unit: 'HOURS')
        buildDiscarder(logRotator(numToKeepStr: '10'))
        ansiColor('xterm')
    }

    stages {
        stage('Checkout & Lint') {
            agent {
                node {
                    label 'linux && docker'
                }
            }
            steps {
                checkout scm
                sh 'make lint'
            }
        }

        stage('Build Artifacts') {
            agent {
                docker {
                    image 'maven:3.8.6-openjdk-11'
                    args '-v $HOME/.m2:/root/.m2'
                }
            }
            steps {
                sh 'mvn clean package -DskipTests'
            }
            post {
                success {
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }

        stage('Unit Tests') {
            agent {
                kubernetes {
                    yaml '''
                        apiVersion: v1
                        kind: Pod
                        spec:
                          containers:
                          - name: maven
                            image: maven:3.8.6-openjdk-11
                            command: ['cat']
                            tty: true
                    '''
                }
            }
            steps {
                container('maven') {
                    sh 'mvn test'
                }
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Deploy to Staging') {
            agent {
                node {
                    label 'deployment-node'
                }
            }
            steps {
                withCredentials([string(credentialsId: 'staging-api-key', variable: 'API_KEY')]) {
                    sh './deploy.sh staging $API_KEY'
                }
            }
        }
    }

    post {
        always {
            cleanWs()
        }
        failure {
            echo 'Pipeline failed. Please check the logs.'
        }
    }
}
