import java.util.Scanner;
void main() {
Scanner entrada = new Scanner(System.in);
    IO.println("Digite uma palavra: ");
    String palavra = entrada.nextLine();
    if (palavra.trim().equals("")) IO.println("Dado inválido");
    else IO.println(palavra);
}
