import java.util.Scanner;
void main() {
    Scanner entrada = new Scanner(System.in);
    IO.println("Digite o nome de usuário: ");
    String usuario = entrada.next();
    IO.println("Digite a senha de acesso: ");
    String senha = entrada.next();

    if (usuario.equals("atila") && senha.equals("12345")){
        IO.println("Seja bem vindo!");
    }
    else if (usuario.equals("olivi") && senha.equals("54321")) {
        IO.println("Seja bem vindo!");
    } else IO.println("Usuário e senha não conferem!");
}
