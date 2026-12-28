
def call() {
    dependencyCheck(
        additionalArguments: '''
            --scan .
            --format XML
            --out .
            --disableYarnAudit
        ''',
        odcInstallation: 'DP-Check'
    )

    dependencyCheckPublisher(
        pattern: '**/dependency-check-report.xml'
    )
}
