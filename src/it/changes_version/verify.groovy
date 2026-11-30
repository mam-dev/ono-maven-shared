try {
    def pomFile = new File(basedir, 'pom.xml')
    assert pomFile.exists()
    def releasePropertiesFile = new File(basedir, 'release.properties')
    assert releasePropertiesFile.exists()

    def pom = pomFile.text
    assert pom.contains('<version>1-SNAPSHOT</version>'): pom

    def releaseProperties = releasePropertiesFile.text
    assert releaseProperties.contains('scm.tag=ono-maven-shared-policy-test-1.1') : releaseProperties
    // check tag exists
    def tag = 'git tag -l ono-maven-shared-policy-test-1.1'.execute()
    assert tag.waitFor() == 0
} finally {
    // cleanup tag
    assert 'git tag -d ono-maven-shared-policy-test-1.1'.execute().waitFor() == 0
}