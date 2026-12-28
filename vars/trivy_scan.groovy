def call() {
    sh(
        label: 'Trivy filesystem scan',
        script: 'trivy fs --no-progress --format table --output trivyfs.txt .'
    )
}
