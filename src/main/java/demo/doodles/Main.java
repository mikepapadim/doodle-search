package demo.doodles;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import io.micronaut.runtime.Micronaut;

public class Main {

    static final long LAUNCHED = System.currentTimeMillis();

    public static void main(String[] args) throws Exception {
        // with the drivers for CUDA and Metal side by side, TornadoVM would ask for CUDA, also on a Mac
        if (System.getProperty("os.name").startsWith("Mac") && System.getProperty("tornado.metal.priority") == null) {
            System.setProperty("tornado.metal.priority", "100");
        }
        System.setProperty("java.awt.headless", "true");
        System.setProperty("tornado.device.memory", System.getenv().getOrDefault("GPU_MEMORY", "6GB"));
        String folder = System.getenv().getOrDefault("DOODLES_FOLDER", System.getProperty("user.home") + "/.cache/doodle-search");
        if (List.of(args).contains("--train")) {
            int each = Math.min(10_000, Integer.parseInt(System.getenv().getOrDefault("DOODLES", "10000"))); // later ones are for the score
            Training.run(new Library(each, folder), Integer.parseInt(System.getenv().getOrDefault("EPOCHS", "8")), Path.of("doodles.safetensors"));
            System.exit(0);
        }
        Micronaut.build(args).mainClass(Main.class).banner(false).properties(Map.of("doodles.folder", folder)).start();
    }
}
