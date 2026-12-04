pipeline {
    agent any

    options {
        buildDiscarder(logRotator(numToKeepStr: '10'))
        timestamps()
    }

    stages {
        stage('Print Metadata and Environment') {
            steps {
                script {
                    echo "=========================================="
                    echo "          BUILD METADATA                  "
                    echo "=========================================="
                    echo "Job Name:           ${env.JOB_NAME}"
                    echo "Build Number:       ${env.BUILD_NUMBER}"
                    echo "Build URL:          ${env.BUILD_URL}"
                    echo "Node Name:          ${env.NODE_NAME}"
                    echo "Workspace:          ${env.WORKSPACE}"
                    echo "Branch/SCM:         ${env.GIT_BRANCH ?: env.BRANCH_NAME ?: 'N/A'}"
                    echo "Commit Hash:        ${env.GIT_COMMIT ?: 'N/A'}"
                    echo "=========================================="
                    echo "          ENVIRONMENT VARIABLES           "
                    echo "=========================================="
                    
                    // Safely print non-sensitive environment variables
                    env.getEnvironment().sort().each { key, value ->
                        if (!(key =~ /(?i)password|secret|token|key|credential/)) {
                            echo "${key} = ${value}"
                        } else {
                            echo "${key} = ******** (masked)"
                        }
                    }
                }
            }
        }
    }

    post {
        always {
            echo "Pipeline completed."
        }
    }
}
