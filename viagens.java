import java.util.Scanner;
void main(){
    Scanner entrada = new Scanner(System.in);
    IO.println("Informe a distancia da viagem em Km: ");
    double dist = entrada.nextDouble();
    double preco = 0;
    if (dist <= 200) {
        preco = dist * 0.50;
    } else preco = dist * 0.45;
    IO.println("O preço da viagem será: " + preco + "R$");
}