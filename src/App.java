public class App {
    public static void main(String[] args) throws Exception {
        long numeroIntroducido = Integer.parseInt(System.console().readLine("Introduzca un número entero (mayor que cero): "));

        long numero = numeroIntroducido;
        int longitud = 0;

        while (numero != 0) {
            numero /= 10;
            longitud++;
        }

        int primero = (int)(numeroIntroducido/Math.pow(10, longitud - 1));
        long aux = (long)(primero * Math.pow(10, longitud - 1));
        long resultado = (numeroIntroducido - aux) * 10 + primero;

        System.out.println(resultado);
    }
}
