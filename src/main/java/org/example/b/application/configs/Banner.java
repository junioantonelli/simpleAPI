package org.example.b.application.configs;

import org.example.Main;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class Banner {
    public static String GREEN = "\u001B[32m";
    public static String BLUE = "\u001B[34m";
    public static String YELLOW = "\u001B[33m";
    public static String RESET = "\u001B[0m";
    public static String printBanner() {
        String banner = "";
        try (var inputStream = Main.class.getResourceAsStream("/banner.txt")) {
            if (inputStream == null) return "";
            banner = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            // life goes on
        }
        return List.of(GREEN,BLUE,YELLOW).get(Double.valueOf(Math.random()*3).intValue()) + banner + RESET;
    }
}
