plugins {
    id("java")
    id("io.quarkus") version "3.35.2"
    id("io.freefair.lombok") version "9.2.0"
}

group = "uce.edu.ec"
version = "unspecified"

repositories {
    mavenCentral()
}

val quarkusVersion = "3.35.2"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

dependencies {
    // BOM de Quarkus para alinear las versiones
    implementation(enforcedPlatform("io.quarkus.platform:quarkus-bom:$quarkusVersion"))

    // CDI y REST
    implementation("io.quarkus:quarkus-arc")
    implementation("io.quarkus:quarkus-rest")
    implementation("io.quarkus:quarkus-rest-jackson")

    // Rest Client + Descubrimiento Dinámico (Stork & Consul para Quarkus 3.x)
    implementation("io.quarkus:quarkus-rest-client")
    implementation("io.quarkus:quarkus-smallrye-stork")

    // Persistencia y Base de Datos
    implementation("io.quarkus:quarkus-hibernate-orm-panache")
    implementation("io.quarkus:quarkus-jdbc-postgresql")
    implementation("io.quarkus:quarkus-flyway")

    // Tolerancia a fallos (Retry / Fallback)
    implementation("io.quarkus:quarkus-smallrye-fault-tolerance")

    // Cliente Nativo de Consul para Vert.x
    implementation("io.vertx:vertx-consul-client")

    // Proveedor de Service Discovery de Stork para Consul
    implementation("io.smallrye.stork:stork-service-discovery-consul")
}