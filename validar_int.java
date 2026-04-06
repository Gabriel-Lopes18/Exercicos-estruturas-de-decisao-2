import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Digite um número inteiro: ");
    String num = entrada.nextLine();
    if (num.trim().equals("")){
        IO.println("Dado inválido");
    } else {
        int numero = Integer.parseInt(num);
        IO.println(numero);
    }
}
