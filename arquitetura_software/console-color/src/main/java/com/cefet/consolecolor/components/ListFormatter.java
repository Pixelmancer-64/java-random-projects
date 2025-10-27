package com.cefet.consolecolor.components;

interface ListFormatter {

    String format(Double[] numbers) throws InvalidColorException;    

    String format(Double[] numbers, boolean monochromatic) throws InvalidColorException;    

}