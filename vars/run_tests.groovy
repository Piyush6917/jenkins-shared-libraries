def call(List<String> directories = ['backend', 'frontend']) {
    if (!directories) {
        error('At least one project directory is required.')
    }

    directories.each { projectDirectory ->
        if (!(projectDirectory in ['backend', 'frontend'])) {
            error("Unsupported test directory: ${projectDirectory}")
        }

        dir(projectDirectory) {
            sh 'npm ci'
            if (projectDirectory == 'backend') {
                sh 'npm test -- --runInBand --watch=false --watchAll=false'
            } else {
                sh 'npm test -- --runInBand --coverage'
            }
        }
    }
}
