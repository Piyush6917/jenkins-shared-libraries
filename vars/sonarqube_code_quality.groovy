
def call() {
    timeout(time: 5, unit: 'MINUTES') {
        def qualityGate = waitForQualityGate(
            abortPipeline: true
        )

        echo "SonarQube Quality Gate: ${qualityGate.status}"
    }
}
