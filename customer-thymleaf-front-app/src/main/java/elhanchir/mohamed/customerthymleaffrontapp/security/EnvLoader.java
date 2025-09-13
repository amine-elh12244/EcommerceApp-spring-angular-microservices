package elhanchir.mohamed.customerthymleaffrontapp.security;

import io.github.cdimascio.dotenv.Dotenv;

public class EnvLoader {
    public static void loadEnv(String dotenvDir) {
        Dotenv dotenv = Dotenv.configure()
                .directory(dotenvDir)
                .load();

        dotenv.entries().forEach(entry ->
                System.setProperty(entry.getKey(), entry.getValue())
        );
    }
}
