public class App {
    public static void main(String[] args) throws Exception {
        System.out.println(
                "Por favor, vaya introduciendo números enteros positivos. Para terminar, introduzca un número primo:");
        int num;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int contador = 0;
        int suma = 0;
        double media;
        boolean esPrimo = false;

        while (!esPrimo) {
            num = Integer.parseInt(System.console().readLine());
            if (num < 2) {
                esPrimo = false;
            } else {
                esPrimo = true;
                for (int i = 2; i <= Math.sqrt(num); i++) {
                    if (num % i == 0) {
                        esPrimo = false;
                    }
                }
            }
            if (!esPrimo) {
                if (num > max) {
                    max = num;
                }
                if (num < min) {
                    min = num;
                }
                suma += num;
                contador++;
            }
        }

        media = (contador > 0) ? (double) suma / contador : 0;

        System.out.printf("""
                Ha introducido %d números no primos.
                Máximo: %d
                Mínimo: %d
                Media: %.2f""",
                contador, max, min, media);
    }
}
