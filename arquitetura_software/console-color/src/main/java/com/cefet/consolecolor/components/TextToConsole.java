package com.cefet.consolecolor.components;

public class TextToConsole implements TextFormatter, ListFormatter {

    @Override
    public String format(String text) {
        return text;
    }

    @Override
    public String formatWithFont(String text, String colorName) throws InvalidColorException {
        ColorEnum c = ColorEnum.fromString(colorName);
        return c.getText() + text + ColorEnum.RESET.getText();
    }

    @Override
    public String formatWithBackground(String text, String colorName) throws InvalidColorException {
        ColorEnum c = ColorEnum.fromString(colorName);
        return c.getBackground() + text + ColorEnum.RESET.getBackground();
    }

    @Override
    public String format(String text, String fontColor, String backgroundColor)
            throws InvalidColorException {
        ColorEnum getText = ColorEnum.fromString(fontColor);
        ColorEnum getBackground = ColorEnum.fromString(backgroundColor);
        return getText.getText() + getBackground.getBackground() + text + ColorEnum.RESET.getText();
    }

    @Override
    public String format(Double[] numbers) throws InvalidColorException{
        if (numbers == null || numbers.length == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < numbers.length; i++) {
            Double d = numbers[i];
            if (d == null) {
                sb.append("null");
            } else {
                String color = d < 0 ? ColorEnum.RED.getText()
                        : d > 0 ? ColorEnum.GREEN.getText()
                                : ColorEnum.BLUE.getText();

                sb.append(color).append(d).append(ColorEnum.RESET.getText());
            }
            if (i < numbers.length - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    @Override
    public String format(Double[] numbers, boolean monochromatic) throws InvalidColorException{

        if(!monochromatic) this.format(numbers);

        if (numbers == null || numbers.length == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
                sb.append(ColorEnum.BLUE.getText());
        for (int i = 0; i < numbers.length; i++) {
            Double d = numbers[i];
            
            if (d == null) {
                sb.append("null");
            } else {
                sb.append(d);
            }

            if (i < numbers.length - 1) {
                sb.append(",");
            }
        }
        return sb.append(ColorEnum.RESET.getText()).toString();
    }
}
