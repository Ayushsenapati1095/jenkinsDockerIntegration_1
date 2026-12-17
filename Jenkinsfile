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
            description: 'Select browser'
        )

        choice(
            name: 'THREAD_COUNT',
            choices: ['3', '1', '2', '4', '5'],
            description: 'Select thread count'
        )

        choice(
            name: 'TEST_SUITE',
            choices: ['regression', 'smoke', 'sanity'],
            description: 'Select test suite'
        )
    }

    environment {

        PROJECT_NAME = 'dockerValidation'

        GRID_URL = 'http://localhost:4444/wd/hub'

        EXECUTION_SOURCE = 'Jenkins'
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

        stage('Build Information') {

            steps {

                echo "Project Name: ${env.PROJECT_NAME}"

                echo "Build Number: ${env.BUILD_NUMBER}"

                echo "Job Name: ${env.JOB_NAME}"

                echo "Workspace: ${env.WORKSPACE}"

                echo "Build URL: ${env.BUILD_URL}"

                echo "Node Name: ${env.NODE_NAME}"

                echo "Grid URL: ${env.GRID_URL}"

                echo "Execution Source: ${env.EXECUTION_SOURCE}"
            }
        }

        stage('Test Execution') {

            environment {
                EXECUTION_TYPE = 'Automation'
            }

            steps {

                echo "Browser: ${params.BROWSER}"

                echo "Thread Count: ${params.THREAD_COUNT}"

                echo "Test Suite: ${params.TEST_SUITE}"

                echo "Execution Type: ${env.EXECUTION_TYPE}"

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
            echo "Build ${env.BUILD_NUMBER} successful"
        }

        failure {
            echo "Build ${env.BUILD_NUMBER} failed"
        }

        always {
            echo "Execution completed for ${env.PROJECT_NAME}"
        }
    }
}