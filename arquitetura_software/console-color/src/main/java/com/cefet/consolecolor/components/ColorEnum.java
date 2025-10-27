package com.cefet.consolecolor.components;

public enum ColorEnum {
    
    BLUE("\u001B[34m",  "\u001B[44m"),
    GREEN("\u001B[32m",  "\u001B[42m"),
    RED("\u001B[31m",  "\u001B[41m"),
    RESET("\u001B[0m", "\u001B[0m");

    private final String text;
    private final String background;


    ColorEnum(String text, String background) {
        this.text = text;
        this.background = background;

    }

    public String getText() {
        return text;
    }

    public String getBackground() {
        return background;
    }

    public static ColorEnum fromString(String text) throws InvalidColorException{
        if (text == null) return RESET;
        try {
            return ColorEnum.valueOf(text.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
        throw new InvalidColorException(text);
    }
    }

}
