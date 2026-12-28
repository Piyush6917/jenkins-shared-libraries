def call(String namespace, String imageName, String tag) {
    if (!(namespace ==~ /[a-z0-9]+(?:[._-][a-z0-9]+)*/)) {
        error("Invalid Docker namespace: ${namespace}")
    }
    if (!(imageName ==~ /[a-z0-9]+(?:[._-][a-z0-9]+)*/)) {
        error("Invalid Docker image name: ${imageName}")
    }
    if (!(tag ==~ /[A-Za-z0-9_][A-Za-z0-9_.-]{0,127}/)) {
        error("Invalid Docker image tag: ${tag}")
    }

    "${namespace}/${imageName}:${tag}"
}
