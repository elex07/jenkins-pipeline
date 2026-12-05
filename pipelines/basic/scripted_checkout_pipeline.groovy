node {
    def appVersion = ''

    try {
        stage('Checkout') {
            checkout scm
        }

        stage('Build and Package') {
            // Replace with your actual build command (e.g., mvn clean package, npm install, etc.)
            sh 'echo "Building application..."'
            sh 'mkdir -p build'
            sh 'echo "Artifact content" > build/artifact.txt'
            
            appVersion = sh(script: "git rev-parse --short HEAD", returnStdout: true).trim()
        }

        stage('Archive Artifacts') {
            archiveArtifacts artifacts: 'build/artifact.txt', 
                             fingerprint: true, 
                             onlyIfSuccessful: true
            
            echo "Successfully built and archived version: ${appVersion}"
        }
    } catch (err) {
        currentBuild.result = 'FAILURE'
        error("Pipeline failed: ${err.message}")
    } finally {
        stage('Cleanup') {
            cleanWs notFailBuild: true
        }
    }
}
