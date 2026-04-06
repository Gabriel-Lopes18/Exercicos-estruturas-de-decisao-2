import java.util.Scanner;
void main() {
Scanner entrada = new Scanner(System.in);
    IO.println("Digite o primeiro número: ");
    double num1 = entrada.nextDouble();
    IO.println("Digite o segundo número: ");
    double num2= entrada.nextDouble();
    IO.println("Digite o terceiro número: ");
    double num3 = entrada.nextDouble();
    IO.println("Digite o quarto número: ");
    double num4 = entrada.nextDouble();
    IO.println("Digite o quinto número: ");
    double num5 = entrada.nextDouble();

    IO.println("Os números digitados foram: " + num1 + " " + num2 + " " + num3 + " " + num4 + " " + num5);
}
