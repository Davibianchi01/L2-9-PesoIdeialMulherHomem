import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite a altura em metros: ");
        double altura = en.nextDouble();

        System.out.print("Digite o peso em kg: ");
        double peso = en.nextDouble();

        System.out.print("Digite o sexo (M/F): ");
        char sexo = en.next().toUpperCase().charAt(0);

        double pesoIdeal;

        if (sexo == 'M') {
            pesoIdeal = (72.7 * altura) - 58;
        } else if (sexo == 'F') {
            pesoIdeal = (62.1 * altura) - 44.7;
        } else {
            System.out.println("Sexo inválido!");
            return;
        }
        System.out.println("\nAltura: " + altura + " m");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Sexo: " + (sexo == 'M' ? "Masculino" : "Feminino"));
        System.out.println("Peso Ideal: " + String.format("%.2f", pesoIdeal) + " kg");


        if (peso > pesoIdeal) {
            System.out.println("Você está acima do peso ideal.");
        } else if (peso < pesoIdeal) {
            System.out.println("Você está abaixo do peso ideal.");
        } else {
            System.out.println("Você está no peso ideal.");
        }
    }
}
