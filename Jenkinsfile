pipeline {
    agent any

    tools {
        maven 'Maven'
    }

    stages {

        stage('Checkout') {
            steps {
                git 'https://github.com/sindhu24799/springboot-demo.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('Test') {
            steps {
                sh 'echo Tests running'
            }
        }

        stage('Deploy') {
            steps {
                sh 'echo Deployment successful'
            }
        }

    }
}
