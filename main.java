import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== SISTEMA DE SIMULAÇÃO SOLAR =====");

        System.out.print("Nome do cliente: ");
        String nome = scanner.nextLine();

        System.out.print("CPF/CNPJ: ");
        String cpf = scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("Consumo mensal (kWh): ");
        double consumo = scanner.nextDouble();

        Cliente cliente = new Cliente(nome, cpf, endereco, consumo);

        Simulacao simulacao = new Simulacao(cliente);
        simulacao.mostrarResultado();
    }
}