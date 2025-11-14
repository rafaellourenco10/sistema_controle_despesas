import java.util.*;
import despesas.*;
import tipos.*;
import usuarios.*;

public class Menu {

    private Scanner sc = new Scanner(System.in);

    // Listas para armazenar dados em memória
    private List<Despesa> despesas = new ArrayList<>();
    private List<TipoDespesa> tipos = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();

    public void exibirMenuPrincipal() {
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE CONTROLE DE DESPESAS ===");
            System.out.println("1. Entrar Despesa");
            System.out.println("2. Anotar Pagamento");
            System.out.println("3. Listar Despesas em Aberto");
            System.out.println("4. Listar Despesas Pagas");
            System.out.println("5. Gerenciar Tipos de Despesa");
            System.out.println("6. Gerenciar Usuários");
            System.out.println("7. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> entrarDespesa();
                case 2 -> anotarPagamento();
                case 3 -> listarDespesas(false);
                case 4 -> listarDespesas(true);
                case 5 -> gerenciarTiposDespesa();
                case 6 -> gerenciarUsuarios();
                case 7 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida!");
            }

        } while (opcao != 7);
    }

    // -----------------------------------------------------
    // 1. ENTRAR DESPESA
    // -----------------------------------------------------
    private void entrarDespesa() {
        System.out.println("\n=== ENTRAR DESPESA ===");

        System.out.print("Descrição: ");
        String desc = sc.nextLine();

        System.out.print("Valor: ");
        double valor = sc.nextDouble();
        sc.nextLine();

        System.out.print("Data: ");
        String data = sc.nextLine();

        System.out.println("Tipo:");
        System.out.println("1. Transporte");
        System.out.println("2. Alimentação");
        System.out.println("3. Eventual");
        System.out.print("Escolha: ");

        int tipo = sc.nextInt();
        sc.nextLine();

        Despesa d = switch (tipo) {
            case 1 -> new Transporte(desc, valor, data);
            case 2 -> new Alimentacao(desc, valor, data);
            case 3 -> new Eventual(desc, valor, data);
            default -> null;
        };

        if (d == null) {
            System.out.println("Tipo inválido!");
            return;
        }

        despesas.add(d);

        System.out.println("Despesa adicionada!");
    }

    // -----------------------------------------------------
    // 2. ANOTAR PAGAMENTO
    // -----------------------------------------------------
    private void anotarPagamento() {
        System.out.println("\n=== ANOTAR PAGAMENTO ===");

        if (despesas.isEmpty()) {
            System.out.println("Nenhuma despesa cadastrada.");
            return;
        }

        listarTodasDespesas();

        System.out.print("Escolha o índice da despesa: ");
        int i = sc.nextInt();
        sc.nextLine();

        if (i < 0 || i >= despesas.size()) {
            System.out.println("Índice inválido.");
            return;
        }

        if (despesas.get(i) instanceof Pagavel pagavel) {

    System.out.print("Valor pago: ");
    double valor = sc.nextDouble();
    sc.nextLine();

    System.out.print("Data do pagamento: ");
    String data = sc.nextLine();

    pagavel.registrarPagamento(valor, data);

    System.out.println("Pagamento registrado!");
} 
else {
    System.out.println("Erro: esta despesa não implementa Pagavel!");
}
    }


    // -----------------------------------------------------
    // 3 e 4. LISTAR DESPESAS
    // -----------------------------------------------------
    private void listarDespesas(boolean pagas) {
        System.out.println("\n=== DESPESAS " + (pagas ? "PAGAS" : "EM ABERTO") + " ===");

        for (Despesa d : despesas) {
            boolean estaPaga = (d instanceof Pagavel p && p.isPaga());

            if (pagas == estaPaga) {
                System.out.println(d);
            }
        }
    }

    private void listarTodasDespesas() {
        System.out.println("\n=== TODAS AS DESPESAS ===");
        for (int i = 0; i < despesas.size(); i++) {
            System.out.println(i + " - " + despesas.get(i));
        }
    }

    // -----------------------------------------------------
    // 5. TIPOS DE DESPESA
    // -----------------------------------------------------
    private void gerenciarTiposDespesa() {
        int op;

        do {
            System.out.println("\n=== TIPOS DE DESPESA ===");
            System.out.println("1. Criar Tipo");
            System.out.println("2. Listar Tipos");
            System.out.println("3. Voltar");
            System.out.print("Escolha: ");

            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 -> criarTipo();
                case 2 -> listarTipos();
            }

        } while (op != 3);
    }

    private void criarTipo() {
        System.out.print("ID do tipo: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        tipos.add(new TipoDespesa(id, nome));

        System.out.println("Tipo criado!");
    }

    private void listarTipos() {
        System.out.println("\n=== LISTA DE TIPOS ===");
        for (TipoDespesa t : tipos) {
            System.out.println(t);
        }
    }

    // -----------------------------------------------------
    // 6. USUÁRIOS
    // -----------------------------------------------------
    private void gerenciarUsuarios() {
        int op;

        do {
            System.out.println("\n=== USUÁRIOS ===");
            System.out.println("1. Criar usuário");
            System.out.println("2. Listar usuários");
            System.out.println("3. Voltar");
            System.out.print("Escolha: ");

            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 -> criarUsuario();
                case 2 -> listarUsuarios();
            }

        } while (op != 3);
    }

    private void criarUsuario() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Login: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        String criptografada = Criptografia.criptografar(senha);

        usuarios.add(new Usuario(id, login, criptografada));

        System.out.println("Usuário criado!");
    }

    private void listarUsuarios() {
        System.out.println("\n=== USUÁRIOS ===");
        for (Usuario u : usuarios) {
            System.out.println(u);
        }
    }
}

