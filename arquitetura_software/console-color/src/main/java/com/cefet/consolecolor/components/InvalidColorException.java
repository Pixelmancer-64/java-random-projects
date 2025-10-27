package com.cefet.consolecolor.components;

class InvalidColorException extends Exception{
    
    public InvalidColorException(String colorName) {
        super("Invalid color: " + colorName);
    }

}
