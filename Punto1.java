public class Punto1{
   
    
    private String cadena;

    
    public Punto1(String cadena) {
        this.cadena = cadena;
    }

    
    public String getCadena() {
        return cadena;
    }

    
    public char caracterEnPosicion(int pos) {
        return cadena.charAt(pos);
    }

    public int longitud() {
        return cadena.length();
    }

    public int primeraOcurrencia(char c) {
        return cadena.indexOf(c);
    }

    public int ultimaOcurrencia(char c) {
        return cadena.lastIndexOf(c);
    }

    public String enMayusculas() {
        return cadena.toUpperCase();
    }

    public String enMinusculas() {
        return cadena.toLowerCase();
    }

    public boolean esIgualA(Punto1 otra) {
        return cadena.equals(otra.getCadena());
    }

    public boolean esIgualIgnorandoMayusculas(Punto1 otra) {
        return cadena.equalsIgnoreCase(otra.getCadena());
    }

    public String concatenarCon(Punto1 otra) {
        return cadena.concat(" ").concat(otra.getCadena());
    }

    public boolean contiene(String subcadena) {
        return cadena.contains(subcadena);
    }

    public String subcadena(int inicio, int fin) {
        return cadena.substring(inicio, fin);
    }

    public String reemplazar(char viejo, char nuevo) {
        return cadena.replace(viejo, nuevo);
    }

    public void mostrarInfo() {
        System.out.println("Cadena: " + cadena);
        System.out.println("Longitud: " + longitud());
    }

    
    public static void main(String[] args) {

        
        Punto1 m1 = new Punto1(" cadena uno");
        Punto1 m2 = new Punto1(" cadena dos");

        
        m1.mostrarInfo();
        m2.mostrarInfo();

        
        System.out.println("Caracter en posicion 6 de m1: " + m1.caracterEnPosicion(6));

        
        System.out.println("Primera e en m1: " + m1.primeraOcurrencia('e'));

        
        System.out.println("Ultima e en m2: " + m2.ultimaOcurrencia('e'));

       
        System.out.println("m1 en mayusculas: " + m1.enMayusculas());
        System.out.println("m2 en minusculas: " + m2.enMinusculas());

        
        System.out.println("Son iguales: " + m1.esIgualA(m2));
        System.out.println("Son iguales: " + m1.esIgualIgnorandoMayusculas(m2));

        
        System.out.println("Concatenacion: " + m1.concatenarCon(m2));

        // Contiene subcadena
        System.out.println("m1 contiene esta: " + m1.contiene("esta"));

        // Subcadena
        System.out.println("Subcadena (0-6): " + m1.subcadena(0, 6));

        // Reemplazo
        System.out.println("Reemplazo (a -> i): " + m1.reemplazar('a', 'i'));
    }

}
