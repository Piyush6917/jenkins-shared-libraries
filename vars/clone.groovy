def call(String repositoryUrl, String branch = 'main', String credentialsId = null) {
    if (!repositoryUrl?.trim()) {
        error('A repository URL is required.')
    }
    if (!branch?.trim()) {
        error('A branch name is required.')
    }

    def checkoutOptions = [
        branch: branch,
        url: repositoryUrl,
        changelog: false,
        poll: false
    ]
    if (credentialsId?.trim()) {
        checkoutOptions.credentialsId = credentialsId
    }

    git checkoutOptions
}
