package config;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class ConfigReader {
    private static ConfigDTO config;

    static {
        ObjectMapper mapper = new ObjectMapper();
        try {
            config = mapper.readValue(new File("src/main/resources/config.json"), ConfigDTO.class);
        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать config.json", e);
        }
    }

    public static String getBrowser() {
        return config.getBrowser();
    }

    public static String getBaseUrl() {
        return config.getBaseUrl();
    }
}
