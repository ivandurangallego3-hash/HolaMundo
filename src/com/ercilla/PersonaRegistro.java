package com.Ercilla;

public record PersonaRegistro() {
    public String toString (){
        //hola
        //System.out.println("Esta instruccion es inservible");
        return "%s %s" .formatted(nombre, apellidos);
    }
}