pipeline {
    agent any

    stages {
        stage('Parallel Execution') {
            failFast true
            parallel {
                stage('Test Group A') {
                    steps {
                        echo 'Running tests for Group A...'
                        sh 'echo "Group A passed"'
                    }
                }
                stage('Test Group B') {
                    steps {
                        echo 'Running tests for Group B...'
                        sh 'echo "Group B passed"'
                    }
                }
                stage('Test Group C') {
                    steps {
                        echo 'Running tests for Group C...'
                        sh 'echo "Group C passed"'
                    }
                }
            }
        }
    }
}
