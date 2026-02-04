package com.thekuzea.sandbox.quartz.support;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class PropertiesUtils {

    public static Properties readProperties(final String fileName) {
        final Properties properties = new Properties();
        try (InputStream is = PropertiesUtils.class.getClassLoader()
                .getResourceAsStream(fileName)) {

            if (is == null) {
                throw new IllegalStateException(String.format("%s not found in classpath", fileName));
            }

            properties.load(is);
        } catch (IOException e) {
            throw new IllegalStateException(String.format("Failed to load %s", fileName), e);
        }

        return properties;
    }

    public static String getStringProperty(final Properties source, final String key) {
        return source.getProperty(key);
    }

    public static int getIntegerProperty(final Properties source, final String key) {
        return Integer.parseInt(source.getProperty(key));
    }
}
