import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.print("Digite o tipo de combustível (A - Álcool, G - Gasolina): ");
    char tipo = entrada.next().toUpperCase().charAt(0);

    System.out.print("Digite a quantidade de litros: ");
    double litros = entrada.nextDouble();

    double precoLitro;
    double descontoPorLitro;

    if (tipo == 'A') {
        precoLitro = 2.89;

        if (litros <= 20) {
            descontoPorLitro = 0.03;
        } else {
            descontoPorLitro = 0.05;
        }
    }
    else if (tipo == 'G') {
        precoLitro = 4.95;

        if (litros <= 20) {
            descontoPorLitro = 0.04;
        } else {
            descontoPorLitro = 0.06;
        }
    }
    else {
        System.out.println("Tipo de combustível inválido!");
        return;
    }

    double valorBruto = litros * precoLitro;
    double desconto = valorBruto * descontoPorLitro;
    double valorFinal = valorBruto - desconto;

    // Saída
    System.out.printf("Valor a pagar: R$ %.2f%n", valorFinal);
}
