def call(String backendTag, String frontendTag) {
    String backendReference = docker_image_reference(
        'piyushp27',
        'wanderlust-backend-beta',
        backendTag
    )
    String frontendReference = docker_image_reference(
        'piyushp27',
        'wanderlust-frontend-beta',
        frontendTag
    )

    updateImage('kubernetes/backend.yaml', backendReference)
    updateImage('kubernetes/frontend.yaml', frontendReference)
}

private void updateImage(String manifestPath, String imageReference) {
    String manifest = readFile(file: manifestPath)
    int imageCount = 0
    String updatedManifest = manifest.replaceAll(/(?m)^([ \t]*image:[ \t]*)[^\r\n]*$/) {
        match, prefix ->
            imageCount++
            "${prefix}${imageReference}"
    }

    if (imageCount != 1) {
        error("Expected exactly one image entry in ${manifestPath}, found ${imageCount}.")
    }

    writeFile(file: manifestPath, text: updatedManifest)
}
