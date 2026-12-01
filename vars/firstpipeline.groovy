// pipeline +  groovy
// we need to import the method calculator class from com.i27academy.builds package

import com.i27academy.builds.Calculator

def call(Map pipelineparams) {  // call method will be accepting map named called pipeline as arguments
    
    // An instance of the class called Calculator is created.
    Calculator calculator = new Calculator(this)

    pipeline {
        agent any
        environment {
            APP_NAME = "${pipelineparams.appName}"// this valuse should come from micro services
        }
        stages {
            stage ("Addition Stage") {
                steps {
                    script {
                        echo "Printing sum of two numbers"
                        Println calculator.add(3,6)
                        echo "Micro Service name is: ${APP_NAME}"
                    }
                }
            }
            stage ("Second Stage") {
                steps {
                    echo "Printing Second Stage"
                }
            }
        }
    }
}
