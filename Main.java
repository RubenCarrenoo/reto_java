public class Main {

    public static void main(String[] args) {

        // Constante declarada con "final"
        final double PI = 3.1416;

        // Declaración de los 8 tipos de datos primitivos
        boolean esEstudiante = true;
        byte edadEnAnios = 20;
        short anioDeNacimiento = 2005;
        int numeroDeDocumento = 123456789;
        long poblacionMundial = 8000000000L;
        float promedioDeNotas = 4.5f;
        double saldoDeCuenta = 1500000.75;
        char inicialDelNombre = 'J';

        // Mensaje inicial en consola
        System.out.println("¡Bienvenido al programa de tipos de datos en Java!");
        System.out.println("--------------------------------------------------");

        // Impresión de cada variable identificando su tipo
        System.out.println("Valor boolean: " + esEstudiante);
        System.out.println("Valor byte: " + edadEnAnios);
        System.out.println("Valor short: " + anioDeNacimiento);
        System.out.println("Valor int: " + numeroDeDocumento);
        System.out.println("Valor long: " + poblacionMundial);
        System.out.println("Valor float: " + promedioDeNotas);
        System.out.println("Valor double: " + saldoDeCuenta);
        System.out.println("Valor char: " + inicialDelNombre);
        System.out.println("Valor de la constante (final) PI: " + PI);
    }
}
