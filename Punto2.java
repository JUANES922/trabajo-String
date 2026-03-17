package scr;

import java.util.Scanner;

public class Punto2 {
 

    
    private String cadena;

    
    public Punto2(String cadena) {
        this.cadena = cadena;
    }

    
    public String getCadena() {
        return cadena;
    }

    public void setCadena(String cadena) {
        this.cadena = cadena;
    }

    public boolean tieneIgualContenido(Punto2 otra) {
        return this.cadena.equals(otra.getCadena());
    }

    
    public boolean esMismoObjeto(Punto2 otra) {
        return this == otra;
    }

    public String invertir() {
        return new StringBuilder(cadena).reverse().toString();
    }

    public String sinEspaciosInvertida() {
        String sinEspacios = cadena.replace(" ", "");
        return new StringBuilder(sinEspacios).reverse().toString();
    }

    public String sinEspacios() {
        return cadena.replace(" ", "");
    }

    public int contarVocales() {
        int contador = 0;
        String texto = cadena.toLowerCase();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                contador++;
            }
        }
        return contador;
    }


    public static void main(String[] args) {

        Punto2 obj1 = new Punto2("El lenguaje Java");
        Punto2 obj2 = new Punto2("El lenguaje Java");

        System.out.println("Cadena 1: " + obj1.getCadena());
        System.out.println("Cadena 2: " + obj2.getCadena());

        System.out.println(obj1.esMismoObjeto(obj2)
                ? "Son el mismo objeto"
                : "Son objetos diferentes");

        System.out.println(obj1.tieneIgualContenido(obj2)
                ? "Tienen el mismo contenido"
                : "Tienen diferente contenido");

        obj2 = obj1;
        System.out.println(obj1.esMismoObjeto(obj2)
                ? "Ahora sí son el mismo objeto"
                : "Siguen siendo objetos diferentes");

        Scanner sc = new Scanner(System.in);

        System.out.print("\nIngrese una palabra: ");
        Punto2 palabra = new Punto2(sc.nextLine());
        System.out.println("Original:  " + palabra.getCadena());
        System.out.println("Invertida: " + palabra.invertir());

        System.out.print("\nIngrese una frase: ");
        Punto2 frase = new Punto2(sc.nextLine());
        System.out.println("Sin espacios: " + frase.sinEspacios());
        System.out.println("Invertida:    " + frase.sinEspaciosInvertida());

        System.out.print("\nIngrese otra frase: ");
        Punto2 fraseVocales = new Punto2(sc.nextLine());
        System.out.println("Número de vocales: " + fraseVocales.contarVocales());
    } 
}
