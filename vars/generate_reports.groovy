def call() {
    junit testResults: '**/reports/**/*.xml', allowEmptyResults: true
    archiveArtifacts(
        artifacts: '**/coverage/**, **/reports/**, trivyfs.txt',
        allowEmptyArchive: true,
        fingerprint: true
    )
}
