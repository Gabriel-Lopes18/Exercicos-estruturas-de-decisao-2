import java.util.Scanner;
void main(){
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe o primeiro número: ");
    double num1 = entrada.nextDouble();
    IO.println("Informe o segundo número: ");
    double num2 = entrada.nextDouble();
    IO.println("Informe o terceiro número: ");
    double num3 = entrada.nextDouble();
    double maior = Math.max(num1, Math.max(num2, num3));
    IO.println("O maior entre os 3 numeros é: " + maior);
    double menor = Math.min(num1, Math.min(num2, num3));
    IO.println("O menor entre os 3 numeros é: " + menor);
    double soma = num1 + num2 + num3;
    IO.println("A soma entre os 3 numeros é: " + soma);
    double media = soma / 3;
    IO.println("A media dos 3 numeros é: " + media);
}