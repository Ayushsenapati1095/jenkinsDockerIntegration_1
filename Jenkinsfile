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

        choice(
            name: 'TEST_SUITE',
            choices: ['regression', 'smoke', 'sanity'],
            description: 'Select test suite for execution'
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
                bat 'docker compose version'
            }
        }

        stage('Test Execution') {
            steps {

                echo "Selected Browser: ${params.BROWSER}"

                echo "Thread Count: ${params.THREAD_COUNT}"

                echo "Test Suite: ${params.TEST_SUITE}"

                bat "mvn clean test -Dbrowser=${params.BROWSER} -Dthreads=${params.THREAD_COUNT} -Dsuite=${params.TEST_SUITE}"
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