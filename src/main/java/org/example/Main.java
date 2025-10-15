package org.example;

import org.example.biblioteca.Libro;
import org.example.biblioteca.MaterialBiblioteca;
import org.example.biblioteca.Revista;
import org.example.biblioteca.Tesis;

public class Main {
    public static void main(String[] args) {
        MaterialBiblioteca[] materiales = new MaterialBiblioteca[3];

        materiales[0] = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "Novela");
        materiales[1] = new Revista("National Geographic", "Varios", 2023, 150);
        materiales[2] = new Tesis("Inteligencia Artificial", "Ana Pérez", 2022, "Universidad Nacional");

        for (MaterialBiblioteca material : materiales) {
            material.mostrarInfo();
            System.out.println();
        }
    }
}