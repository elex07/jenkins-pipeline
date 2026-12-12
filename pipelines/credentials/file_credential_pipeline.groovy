pipeline {
    agent any

    environment {
        CONFIG_FILE_CREDENTIALS_ID = 'my-secret-config-file-id'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Use Config File') {
            steps {
                withCredentials([file(credentialsId: "${env.CONFIG_FILE_CREDENTIALS_ID}", variable: 'APP_CONFIG_FILE')]) {
                    sh '''
                        echo "The secret config file is temporarily available at: ${APP_CONFIG_FILE}"
                        
                        # Example usage: Copy or use the file in your build process
                        cp "${APP_CONFIG_FILE}" ./config.json
                        
                        # Run your build/test using the config
                        # ./build.sh --config ./config.json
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
