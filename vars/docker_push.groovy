def call(
    String imageName,
    String tag,
    String namespace = 'piyushp27',
    String credentialsId = 'DockerHub-cred'
) {
    if (!credentialsId?.trim()) {
        error('A Jenkins Docker Hub credentials ID is required.')
    }

    String imageReference = docker_image_reference(namespace, imageName, tag)
    withCredentials([
        usernamePassword(
            credentialsId: credentialsId,
            usernameVariable: 'DOCKER_USERNAME',
            passwordVariable: 'DOCKER_PASSWORD'
        )
    ]) {
        if (env.DOCKER_USERNAME != namespace) {
            error("The Jenkins Docker Hub credential username must be '${namespace}'.")
        }

        try {
            sh 'printf "%s" "$DOCKER_PASSWORD" | docker login --username "$DOCKER_USERNAME" --password-stdin'
            sh "docker push '${imageReference}'"
        } finally {
            sh 'docker logout'
        }
    }
}
