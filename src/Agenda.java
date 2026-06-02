import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Agenda {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Contato> agenda = new ArrayList<Contato>();

        while(true) {
            mostrarMenu();
            int opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao) {
                case 1:
                    adicionarContato(agenda, sc);
                    break;
                case 2:
                    listarContato(agenda);
                    break;
                case 3:
                    procurarContato(agenda, sc);
                    break;
                case 4:
                    excluirContato(agenda, sc);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Erro de Digitação!");


            }
        }

    }

    public static void adicionarContato(List<Contato> agenda, Scanner scanner) {
        System.out.println("Digite o nome do contato");
        String nome = scanner.nextLine();

        System.out.println("Digite o telefone do contato");
        String telefone = scanner.nextLine();

        System.out.println("Digite o e-mail do contato");
        String email = scanner.nextLine();

        Contato novoContato = new Contato(nome, telefone, email);
        agenda.add(novoContato);

        System.out.println("Contato Adicionado!");
    }

    public static void listarContato(List<Contato> agenda) {
        for (int i = 0; i < agenda.size(); i++) {
            System.out.println("Contatos: " + (1+i));
            System.out.println(agenda.get(i).toString());
        }
    }

    public static void procurarContato(List<Contato> agenda, Scanner scanner) {
        System.out.println("Digite o nome do contato:");
        String procurar = scanner.nextLine();

        boolean contatoEncontrado = false;

        for (int i = 0; i < agenda.size(); i++) {
            if (procurar.equals(agenda.get(i).getNome())) {

                System.out.println("Contato encontrado!");
                System.out.println(agenda.get(i).toString());

                contatoEncontrado = true;
                break;
            }
        }
        if (!contatoEncontrado) {
            System.out.println("Contato não localizado!");

        }
    }

    public static void excluirContato(List<Contato> agenda, Scanner scanner) {
        System.out.println("Digite o nome do contato que deseja apagar:");
        String procurar = scanner.nextLine();

        boolean contatoEncontrado = false;

        for (int i = 0; i < agenda.size(); i++) {
            if (procurar.equals(agenda.get(i).getNome())) {
                agenda.remove(i);
                System.out.println("Contato apagado com sucesso!");

                contatoEncontrado = true;
                break;
            }
        }
        if (!contatoEncontrado) {
            System.out.println("Contato não encontrado!");
        }
    }


    public static void mostrarMenu() {
        System.out.println("Agenda de Contatos:");
        System.out.println("[1] Adicionar Contato");
        System.out.println("[2] Listar Contatos");
        System.out.println("[3] Procurar Contatos");
        System.out.println("[4] Excluir Contatos");
        System.out.println("[5] Sair");

    }
}
