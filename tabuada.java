import java.util.Scanner;
void main() {
Scanner entrada = new Scanner(System.in);
    IO.println("******************************");
    IO.println("Informe o número da tabuada: ");
    double num = entrada.nextDouble();
    IO.println("******************************");
    for (int i = 1; i <= 10; i++) {
        IO.println(i + " x " + num + " = " + (i * num));
    }
}
