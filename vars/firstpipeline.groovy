// pipeline +  groovy
// we need to import the method calculator class from com.i27academy.builds package

import com.i27academy.builds.calculator

// An instance of the class called Calculator is created.

Calculator calculator = new Calculator(this)

pipeline {
    agent any
    stages {
        stage ("Addition Stage") {
            steps {
                script {
                    echo "Printing sum of two numbers"
                    Println calculator.add(3,6)
                }
            }
        }
    }
}