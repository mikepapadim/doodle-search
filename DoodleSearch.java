///usr/bin/env -S -u TORNADOVM_HOME jbang "$0" "$@" ; exit $?
//JAVA 25+
//DESCRIPTION Draw something, and the GPU names it and compares it with a million doodles while you draw. Micronaut, jitNN, TornadoVM.
//DEPS io.micronaut.platform:micronaut-platform:5.2.11@pom
//DEPS io.micronaut:micronaut-http-server-netty
//DEPS io.micronaut:micronaut-websocket
//DEPS io.micronaut:micronaut-inject-java
//DEPS io.micronaut.serde:micronaut-serde-jackson
//DEPS io.micronaut.serde:micronaut-serde-processor
//DEPS org.yaml:snakeyaml
//DEPS ch.qos.logback:logback-classic
//DEPS ai.beestream:jitnn-nn:0.3.0
//DEPS io.github.beehive-lab:tornado-api:8.3.1-jdk22plus
//DEPS io.github.beehive-lab:tornado-runtime:8.3.1-jdk22plus
//DEPS io.github.beehive-lab:tornado-drivers-cuda:8.3.1-jdk22plus
//DEPS io.github.beehive-lab:tornado-drivers-metal:8.3.1-jdk22plus
//DEPS io.github.beehive-lab:tornado-cublas:8.3.1-jdk22plus
//DEPS io.github.beehive-lab:tornado-cudnn:8.3.1-jdk22plus
//DEPS io.github.beehive-lab:tornado-mlx:8.3.1-jdk22plus
//SOURCES src/main/java/demo/doodles/Main.java
//SOURCES src/main/java/demo/doodles/Match.java
//SOURCES src/main/java/demo/doodles/Finder.java
//SOURCES src/main/java/demo/doodles/Library.java
//SOURCES src/main/java/demo/doodles/Network.java
//SOURCES src/main/java/demo/doodles/Training.java
//SOURCES src/main/java/demo/doodles/Sketch.java
//SOURCES src/main/java/demo/doodles/Desk.java
//SOURCES src/main/java/demo/doodles/Sockets.java
//SOURCES src/main/java/demo/doodles/DoodleApi.java
//FILES application.properties=src/main/resources/application.properties
//FILES logback.xml=src/main/resources/logback.xml
//FILES categories.txt=src/main/resources/categories.txt
//FILES doodles.safetensors=src/main/resources/doodles.safetensors
//FILES kernel/Network.java=src/main/java/demo/doodles/Network.java
//FILES kernel/Match.java=src/main/java/demo/doodles/Match.java
//FILES public/index.html=src/main/resources/public/index.html
//FILES public/style.css=src/main/resources/public/style.css
//FILES public/app.js=src/main/resources/public/app.js
//FILES public/pad.js=src/main/resources/public/pad.js
//COMPILE_OPTIONS -parameters -proc:full
//RUNTIME_OPTIONS --enable-native-access=ALL-UNNAMED

/** jbang DoodleSearch.java           then open http://localhost:8086
 *  jbang DoodleSearch.java --train   makes the network's weights again */
public class DoodleSearch {
    public static void main(String[] args) throws Exception {
        demo.doodles.Main.main(args);
    }
}
