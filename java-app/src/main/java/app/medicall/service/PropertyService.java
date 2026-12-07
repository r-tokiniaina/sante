package app.medicall.service;

import java.io.InputStream;
import java.util.Properties;

public class PropertyService {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = PropertyService.class
                .getClassLoader()
                .getResourceAsStream("application.properties")) {
            properties.load(input);
        }
        catch (Exception e) {
            throw new RuntimeException("Cannot load configuration", e);
        }
    }

    private static String get(String key) {
        return properties.getProperty(key);
    }

    public static String getDatabaseUser() {
        return get("DATABASE_USER");
    }

    public static String getDatabasePassword() {
        return get("DATABASE_PASSWORD");
    }

    public static String getDatabaseUrl() {
        return get("DATABASE_URL");
    }

    public static String getJavaApp() {
        return get("JAVA_APP");
    }
}
