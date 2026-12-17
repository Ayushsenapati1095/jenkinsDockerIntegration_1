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

        choice(
            name: 'THREAD_COUNT',
            choices: ['3', '1', '2', '4', '5'],
            description: 'Select parallel thread count'
        )
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Environment Validation') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
                bat 'docker version'
                bat 'docker compose version'
            }
        }

        stage('Test Execution') {
            steps {

                echo "Selected Browser: ${params.BROWSER}"

                echo "Thread Count: ${params.THREAD_COUNT}"

                bat "mvn clean test -Dbrowser=${params.BROWSER} -Dthreads=${params.THREAD_COUNT}"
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