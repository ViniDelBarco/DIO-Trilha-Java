import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Bem vindo ao nosso banco!\n Por gentileza preechena as informações solicitadas" +
                           " para criação da conta:");

        System.out.println("Digite o número da conta.");
        int conta = sc.nextInt();
        sc.nextLine();

        System.out.println("Digite o número da agencia.");
        String agencia = sc.nextLine();

        System.out.println("Digite o seu nome completo.");
        String nomeCompleto = sc.nextLine();

        System.out.println("Digite o valor para o primeiro depósito.");
        Double primeiroDep = sc.nextDouble();

        System.out.println("Olá " + nomeCompleto + ", obrigado por criar uma conta em nosso banco.\n Sua agência é: " +
                agencia + " \n Conta: " + conta +" \n Seu saldo é: " + primeiroDep + " \n O mesmo já se encontra"
                + " disponível para saque.");

        // Testes de construtores, métodos de saque, deposito, transferencia e tratamento de erros.
        /*Usuario usuario1 = new Usuario("Mario", "Andrade",
                            LocalDate.of(1953, 5, 30), "m300553");
        Usuario usuario2 = new Usuario("Joana", "Rocha da Silva",
                            LocalDate.of(1973, 2, 6), "j060273");

        ContaTerminal conta1 = new ContaTerminal(1021, "067-8", usuario1);
        ContaTerminal conta2 = new ContaTerminal(1075, "075-6", usuario2);

        conta1.depositar(new BigDecimal("500.00"));
        conta2.depositar(new BigDecimal("200.00"));

        try {
            conta1.depositar(new BigDecimal("150.00"));
            conta1.sacar(new BigDecimal("1000.00"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Operação finalizada!");
        }
        exibirDadosConta(conta1);
        try {
            conta2.depositar(new BigDecimal("250.00"));
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        } finally {
            System.out.println("Operação finalizada!");
        }

        conta1.transferir(new BigDecimal (150), conta2);



        exibirDadosConta(conta2);*/
    }

    // Metodo para padronizar a mensagem de exibição das informações da conta após criação.
    public static void exibirDadosConta(ContaTerminal conta) {
        System.out.println("Olá " + conta.getUsuario().getNome() + " " + conta.getUsuario().getSobrenome()
                + ", obrigado por criar uma conta em nosso banco, sua agência é "
                + conta.getAgenciaConta() + ",\n conta " + conta.getNumeroConta() + " e o seu saldo é de "
                + conta.getSaldo()
                + ". A função saque já está disponível.");
    }
}

