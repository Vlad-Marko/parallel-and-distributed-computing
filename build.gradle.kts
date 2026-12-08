plugins {
    id("java")
    application
}

group = "druzhytskyi"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")


}



dependencies {
    testImplementation("junit:junit:4.13.2")
    testRuntimeOnly("org.junit.vintage:junit-vintage-engine:5.10.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

dependencies {
    implementation(files("libs/pcdp-core-0.0.4-SNAPSHOT.jar"))
    testImplementation(files("libs/pcdp-core-0.0.4-SNAPSHOT.jar"))
}
dependencies {
    implementation(files("libs/hjlib-cooperative-0.1.5-SNAPSHOT.jar"))
    testImplementation(files("libs/hjlib-cooperative-0.1.5-SNAPSHOT.jar"))
}

tasks.named<Test>("test") {
    useJUnitPlatform()
}

application {
    mainClass = "druzhytskyi.lab1.PhoneBookDruzhytskyi"
}


tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}

files("druzhytskyi/edu/uu/labs/lab3/pcdp-core-0.0.4-SNAPSHOT.jar")

tasks.test {
    useJUnitPlatform()
    maxHeapSize = "4G"
}