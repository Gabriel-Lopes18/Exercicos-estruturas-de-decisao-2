import java.util.Scanner;
void main() {
        Scanner entrada = new Scanner(System.in);
        int opcao;
        do {
            IO.println("******************************");
            IO.println("CÁLCULO DE GRANDEZAS ELÉTRICAS");
            IO.println("******************************");
            IO.println("1. Tensão (em Volt)");
            IO.println("2. Resistência (em Ohm)");
            IO.println("3. Corrente (em Ampére)");
            IO.println("4. Sair do programa");
            IO.println("******************************");
            IO.print("Qual grandeza deseja calcular? ");

            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    IO.print("Informe a Resistência (Ohm): ");
                    double R1 = entrada.nextDouble();

                    IO.print("Informe a Corrente (Ampére): ");
                    double I1 = entrada.nextDouble();

                    double U = R1 * I1;
                    System.out.printf("Tensão (U) = %.2f V%n", U);
                    break;

                case 2:
                    IO.print("Informe a Tensão (Volt): ");
                    double U2 = entrada.nextDouble();

                    IO.print("Informe a Corrente (Ampére): ");
                    double I2 = entrada.nextDouble();

                    if (I2 == 0) {
                        IO.println("Erro: Corrente não pode ser zero!");
                    } else {
                        double R = U2 / I2;
                        System.out.printf("Resistência (R) = %.2f Ω%n", R);
                    }
                    break;

                case 3:
                    IO.print("Informe a Tensão (Volt): ");
                    double U3 = entrada.nextDouble();

                    IO.print("Informe a Resistência (Ohm): ");
                    double R3 = entrada.nextDouble();

                    if (R3 == 0) {
                        IO.println("Erro: Resistência não pode ser zero!");
                    } else {
                        double I = U3 / R3;
                        System.out.printf("Corrente (I) = %.2f A%n", I);
                    }
                    break;

                case 4:
                    IO.println("Encerrando o programa...");
                    break;

                default:
                    IO.println("Opção inválida!");
            }

            IO.println();

        } while (opcao != 4);
    }
