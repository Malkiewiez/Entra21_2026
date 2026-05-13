
import java.util.ArrayList;
import java.util.Scanner;

class Pessoa {

    int codigo;
    String nome;
    double salario;

    public Pessoa(int codigo, String nome, double salario) {
        this.codigo = codigo;
        this.nome = nome;
        this.salario = salario;
    }
}

public class CadastroPessoas {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        ArrayList<Pessoa> pessoas = new ArrayList<>();

        double[] salarios = new double[100];
        int totalSalarios = 0;

        int opcao;

        do {

            System.out.println("===== MENU =====");
            System.out.println("1 - Cadastrar Pessoa");
            System.out.println("2 - Listar Pessoas");
            System.out.println("3 - Buscar Pessoa por Nome");
            System.out.println("4 - Editar Pessoa por Código");
            System.out.println("5 - Remover Pessoa por Código");
            System.out.println("6 - Exibir Resumo Salarial");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Digite o código: ");
                    int codigo = entrada.nextInt();
                    entrada.nextLine();

                    boolean codigoExiste = false;

                    for (int i = 0; i < pessoas.size(); i++) {
                        if (pessoas.get(i).codigo == codigo) {
                            codigoExiste = true;
                        }
                    }

                    if (codigoExiste) {
                        System.out.println("Código já cadastrado!");
                        break;
                    }

                    System.out.print("Digite o nome: ");
                    String nome = entrada.nextLine();

                    System.out.print("Digite o salário: ");
                    double salario = entrada.nextDouble();

                    Pessoa pessoa = new Pessoa(codigo, nome, salario);

                    pessoas.add(pessoa);

                    salarios[totalSalarios] = salario;
                    totalSalarios++;

                    if (salario >= 5000) {
                        System.out.println("Salário alto.");
                    } else {
                        System.out.println("Salário baixo.");
                    }

                    System.out.println("Pessoa cadastrada com sucesso!");
                    break;

                case 2:

                    System.out.println("===== LISTA DE PESSOAS =====");

                    for (int i = 0; i < pessoas.size(); i++) {

                        Pessoa p = pessoas.get(i);

                        System.out.println("Código: " + p.codigo);
                        System.out.println("Nome: " + p.nome);
                        System.out.println("Salário: " + p.salario);
                        System.out.println("-------------------------");
                    }

                    break;

                case 3:

                    System.out.print("Digite o nome para busca: ");
                    String busca = entrada.nextLine();

                    boolean encontrado = false;

                    for (int i = 0; i < pessoas.size(); i++) {

                        Pessoa p = pessoas.get(i);

                        if (p.nome.equalsIgnoreCase(busca)) {

                            System.out.println("Pessoa encontrada!");
                            System.out.println("Código: " + p.codigo);
                            System.out.println("Nome: " + p.nome);
                            System.out.println("Salário: " + p.salario);

                            encontrado = true;
                        }
                    }

                    if (encontrado == false) {
                        System.out.println("Pessoa não encontrada.");
                    }

                    break;

                case 4:

                    System.out.print("Digite o código da pessoa: ");
                    int codigoEditar = entrada.nextInt();
                    entrada.nextLine();

                    boolean editado = false;

                    for (int i = 0; i < pessoas.size(); i++) {

                        Pessoa p = pessoas.get(i);

                        if (p.codigo == codigoEditar) {

                            System.out.print("Novo nome: ");
                            p.nome = entrada.nextLine();

                            System.out.print("Novo salário: ");
                            p.salario = entrada.nextDouble();

                            editado = true;

                            System.out.println("Pessoa editada com sucesso!");
                        }
                    }

                    if (editado == false) {
                        System.out.println("Pessoa não encontrada.");
                    }

                    break;

                case 5:

                    System.out.print("Digite o código da pessoa para remover: ");
                    int codigoRemover = entrada.nextInt();

                    boolean removido = false;

                    for (int i = 0; i < pessoas.size(); i++) {

                        Pessoa p = pessoas.get(i);

                        if (p.codigo == codigoRemover) {

                            pessoas.remove(i);

                            removido = true;

                            System.out.println("Pessoa removida com sucesso!");
                            break;
                        }
                    }

                    if (removido == false) {
                        System.out.println("Pessoa não encontrada.");
                    }

                    break;

                case 6:

                    if (pessoas.size() == 0) {
                        System.out.println("Nenhuma pessoa cadastrada.");
                        break;
                    }

                    double maior = pessoas.get(0).salario;
                    double menor = pessoas.get(0).salario;
                    double soma = 0;

                    for (int i = 0; i < pessoas.size(); i++) {

                        double salarioAtual = pessoas.get(i).salario;

                        if (salarioAtual > maior) {
                            maior = salarioAtual;
                        }

                        if (salarioAtual < menor) {
                            menor = salarioAtual;
                        }

                        soma += salarioAtual;
                    }

                    double media = soma / pessoas.size();

                    System.out.println("===== RESUMO SALARIAL =====");
                    System.out.println("Maior salário: " + maior);
                    System.out.println("Menor salário: " + menor);
                    System.out.println("Média salarial: " + media);

                    break;

                case 7:

                    System.out.println("Encerrando o sistema...");
                    break;

                default:

                    System.out.println("Opção inválida!");
            }

        } while (opcao != 7);

        entrada.close();
    }
}
