import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe a velocidade em que o carro estava: ");
    double vel = entrada.nextDouble();
    double multa = 0;
    double excesso = 0;
    if (vel > 80) {
        excesso = vel - 80;
        multa = excesso * 50;
        IO.println("Você recebeu uma multa por excesso de velocidade!");
        IO.println("O valor da multa será de: " + multa);
    }
    else IO.println("Dentro do limite de velocidade!");
}