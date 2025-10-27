package com.cefet.consolecolor;

import java.util.Arrays;
import java.util.List;

import com.cefet.consolecolor.components.TextToConsole;

public class App {
    public static void main(String[] args) throws Exception {
        TextToConsole textToConsole = new TextToConsole();
        Double[] n = {1.0, 2.0, 3.0,0.0, -1.0,5.3, 5.0};

        List<String> texts = Arrays.asList(
            textToConsole.format("hugo billé martins", "blue", "green"),
            textToConsole.format("hugo billé martins", "blue", "red"),
            textToConsole.format("hugo billé martins", "red", "red"),
            textToConsole.format("hugo billé martins", "green", "red"),

            textToConsole.format(n),
            textToConsole.format(n, true)
        );


        for(String text: texts){
            System.err.println(text);
        }

    }
}
 