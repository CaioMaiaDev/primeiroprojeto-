import java.util.Scanner;

public class Variaveis {
    public static void main(String[] args) {
        System.out.println("Graus Celsius:");
        Scanner leitor = new Scanner(System.in);

        int temperaturaCelsius = leitor.nextInt();

        double temperaturaFahrenheit = (temperaturaCelsius * 9 / 5.0) + 32;

        System.out.println("A temperatura em grau Fahrenheit é: " + temperaturaFahrenheit);
    }
}
