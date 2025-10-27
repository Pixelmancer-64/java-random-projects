package com.cefet.consolecolor.components;

public interface TextFormatter {
    String format(String text) throws InvalidColorException;
    String format(String text, String fgColorName, String bgColorName) throws InvalidColorException;

    String formatWithFont(String text, String colorName) throws InvalidColorException;
    String formatWithBackground(String text, String colorName) throws InvalidColorException;
}
