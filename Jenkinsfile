pipeline {
agent any
tools { jdk 'JDK21' } // name of the JDK set up in Jenkins
triggers { pollSCM('H/5 * * * ') } // check GitHub for new commits every 5 minutes
stages {
stage('Checkout') { steps { checkout scm } }
stage('Build') { steps { script { run('clean compileJava compileTestJava') } } }
stage('Test') { steps { script { run('test') } } }
}
post {
always {
junit 'build/test-results/test/.xml'
archiveArtifacts artifacts: 'build/reports/tests/', allowEmptyArchive: true
}
}
}
def run(String tasks) {
if (isUnix()) { sh "./gradlew ${tasks}" } else { bat "gradlew.bat ${tasks}" }
}