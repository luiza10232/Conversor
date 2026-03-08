package conversor;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<ConversorGenerico> lista = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\nCONVERSOR UNIVERSAL");
            System.out.println("1 - Cadastrar Conversao");
            System.out.println("2 - Consultar Conversoes");
            System.out.println("3 - Alterar Conversao");
            System.out.println("4 - Deletar Conversao");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    sc.nextLine();
                    System.out.print("Usuario: ");
                    String usuario = sc.nextLine();

                    System.out.println("1 - Termico");
                    System.out.println("2 - Energetico");
                    int tipo = sc.nextInt();

                    System.out.print("Valor: ");
                    double valor = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Unidade Origem: ");
                    String origem = sc.nextLine();

                    System.out.print("Unidade Destino: ");
                    String destino = sc.nextLine();

                    ConversorGenerico conversor;

                    // Operador ternário
                    conversor = (tipo == 1)
                            ? new ConversorTermico(valor, origem, destino, usuario)
                            : new ConversorEnergetico(valor, origem, destino, usuario);

                    conversor.calcularConversao();
                    lista.add(conversor);

                    System.out.println("Conversao cadastrada!");
                    break;

                case 2:
                    if (lista.isEmpty()) {
                        System.out.println("Nenhuma conversao cadastrada.");
                    } else {
                        int i = 0;
                        for (ConversorGenerico c : lista) {
                            System.out.println("ID " + i + ": " + c);
                            i++;
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite o ID para alterar: ");
                    int idAlterar = sc.nextInt();

                    if (idAlterar >= 0 && idAlterar < lista.size()) {
                        System.out.print("Novo valor de entrada: ");
                        double novoValor = sc.nextDouble();

                        lista.get(idAlterar).setValorEntrada(novoValor);
                        lista.get(idAlterar).calcularConversao();

                        System.out.println("Conversao atualizada!");
                    } else {
                        System.out.println("ID inválido.");
                    }
                    break;

                case 4:
                    System.out.print("Digite o ID para deletar: ");
                    int idDelete = sc.nextInt();

                    if (idDelete >= 0 && idDelete < lista.size()) {
                        lista.remove(idDelete);
                        System.out.println("Removido com sucesso!");
                    } else {
                        System.out.println("ID invalido.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção invalida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
