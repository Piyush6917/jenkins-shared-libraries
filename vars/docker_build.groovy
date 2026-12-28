def call(String imageName, String tag, String namespace = 'piyushp27') {
    String imageReference = docker_image_reference(namespace, imageName, tag)
    sh(
        label: "Build ${imageReference}",
        script: "docker build --tag '${imageReference}' ."
    )
}
