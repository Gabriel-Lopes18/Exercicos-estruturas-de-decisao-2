import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe o preço do produto: ");
    double preco = entrada.nextDouble();
    System.out.printf("%-10s %-30s %-15s%n", "Código", "Condição de Pagamento", "Desconto (%)");

    System.out.printf("%-10d %-30s %-15.1f%n", 1, "À vista (em espécie)", 10.0);
    System.out.printf("%-10d %-30s %-15.1f%n", 2, "Cartão de débito", 5.0);
    System.out.printf("%-10d %-30s %-15.1f%n", 3, "Cartão de crédito", 3.0);
    System.out.printf("%-10d %-30s %-15.1f%n", 4, "PIX", 7.5);
    IO.println("Informe o código da forma de pagamento: ");
    double pag = entrada.nextDouble();
    double desconto = 0;
    if (pag == 1) {
        desconto = preco - (preco * 10 / 100);
        IO.println("O preço do produto com desconto é: " + desconto);
    }
    else if (pag == 2){
        desconto = preco - (preco * 5 / 100);
        IO.println("O preço do produto com desconto é: " + desconto);
    }
    else if (pag == 3){
        desconto = preco - (preco * 3 / 100);
        IO.println("O preço do produto com desconto é: " + desconto);
    }
    else if (pag == 4){
        desconto = preco - (preco * 7.5 / 100);
        IO.println("O preço do produto com desconto é: " + desconto);
    }
}