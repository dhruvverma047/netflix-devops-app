pipeline {
    agent { label 'slave1' }

    tools {
        maven 'MAVEN'
        jdk 'JAVA'
    }

    environment {
        DOCKER_IMAGE = 'lucifer047/netflix-devops-app'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                url: 'https://github.com/dhruvverma047/netflix-devops-app.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t $DOCKER_IMAGE:$BUILD_NUMBER .'
                sh 'docker tag $DOCKER_IMAGE:$BUILD_NUMBER $DOCKER_IMAGE:latest'
            }
        }
    }
}