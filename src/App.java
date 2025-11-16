public class App {
    public static void main(String[] args) throws Exception {
        int numeroIntroducido = Integer.parseInt(System.console().readLine("Introduzca un número entero (mayor que cero): "));

        int numero = numeroIntroducido;
        int volteado = 0;
        int longitud = 0;
        int numeroFinal = 0;

        while (numero != 0) {
            volteado = (volteado * 10) + (numero % 10);
            numero /= 10;
            longitud++;
        }

        for (int i = 0; i < longitud; i++) {
            if (volteado % 10 == 8 || volteado % 10 == 0){
                volteado /= 10;
            } else {
                numeroFinal = (numeroFinal * 10) + (volteado % 10);
                volteado /= 10;
            }
        }
        if (numeroIntroducido == numeroFinal)
            System.out.println("El gusano númerico no se ha comido ningún digito.");
        else
            System.out.printf("Después de haber sido comido por el gusano numérico se  queda en %d.", numeroFinal);
    }
}
