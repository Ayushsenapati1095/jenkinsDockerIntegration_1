pipeline {

    agent any

    options {
        skipDefaultCheckout()
        disableConcurrentBuilds()
        timestamps()
    }

    parameters {
        choice(
            name: 'BROWSER',
            choices: ['chrome', 'firefox'],
            description: 'Select browser for test execution'
        )
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Pulling code from GitHub'
                checkout scm
            }
        }

        stage('Environment Validation') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
                bat 'docker version'
                bat 'docker-compose --version'
            }
        }

        stage('Test Execution') {
            steps {
                echo "Selected Browser: ${params.BROWSER}"

                bat "mvn clean test -Dbrowser=${params.BROWSER}"
            }

            post {
                always {
                    junit 'target/surefire-reports/TEST-*.xml'
                }
            }
        }
    }

    post {

        success {
            echo 'Pipeline executed successfully'
        }

        failure {
            echo 'Pipeline execution failed'
        }

        always {
            echo 'Pipeline execution completed'
        }
    }
}