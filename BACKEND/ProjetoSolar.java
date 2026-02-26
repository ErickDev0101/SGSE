package BACKEND;
import java.util.Scanner;
import java.text.DecimalFormat;

public class ProjetoSolar {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#.##");

        System.out.println("===== SISTEMA SOLAR =====");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        System.out.print("Estado (SP, MG, BA...): ");
        String estado = sc.nextLine().toUpperCase();

        System.out.print("Consumo mensal (kWh): ");
        double consumo = sc.nextDouble();

        System.out.println("Condições do local:");
        System.out.println("1 - Normal");
        System.out.println("2 - Muita Poeira");
        System.out.println("3 - Muito Calor");
        System.out.println("4 - Poeira + Calor");

        int opcao = sc.nextInt();

        NivelAmbiente nivel;

        switch (opcao) {
            case 2:
                nivel = NivelAmbiente.POEIRA;
                break;
            case 3:
                nivel = NivelAmbiente.CALOR;
                break;
            case 4:
                nivel = NivelAmbiente.POEIRA_CALOR;
                break;
            default:
                nivel = NivelAmbiente.NORMAL;
        }

        // 🔹 Criando cliente
        Cliente cliente = new Cliente(
                nome,
                cpf,
                consumo,
                estado,
                nivel);

        // 🔹 Salvando cliente no banco
        ClienteDAO clienteDAO = new ClienteDAO();
        int clienteId = clienteDAO.salvar(cliente);

        if (clienteId == -1) {
            System.out.println("Erro ao salvar cliente. Encerrando...");
            sc.close(); // Adicione isso aqui para matar o aviso de leak
            return;
        }

        System.out.println("Cliente salvo com ID: " + clienteId);

        // 🔹 Criando módulos
        ModuloSolar economico = new ModuloSolar(
                "Economico 450W",
                0.45, 750, 2.1,
                0.18, 0.0065);

        ModuloSolar premium = new ModuloSolar(
                "Premium 550W",
                0.55, 1100, 2.4,
                0.21, 0.0055);

        // 🔹 Calculando projetos
        ResultadoProjeto projetoEco = CalculadoraSolar.calcularProjeto(cliente, economico);

        ResultadoProjeto projetoPremium = CalculadoraSolar.calcularProjeto(cliente, premium);

        // 🔹 salvar calculos dos projetos
        SimulacaoDAO simulacaoDAO = new SimulacaoDAO();

        simulacaoDAO.salvar(clienteId, "ECONOMICO", projetoEco);
        simulacaoDAO.salvar(clienteId, "PREMIUM", projetoPremium);

        // 🔹 Exibindo resultados
        System.out.println("\n===== ECONÔMICO =====");
        mostrar(projetoEco, df);

        System.out.println("\n===== PREMIUM =====");
        mostrar(projetoPremium, df);

        if (projetoPremium.lucro25Anos > projetoEco.lucro25Anos) {
            System.out.println("\n>>> MELHOR INVESTIMENTO: PREMIUM");
        } else {
            System.out.println("\n>>> MELHOR INVESTIMENTO: ECONÔMICO");
        }

        sc.close();
    }

    public static void mostrar(ResultadoProjeto r, DecimalFormat df) {

        System.out.println("Potência: " + df.format(r.potencia) + " kWp");
        System.out.println("Placas: " + r.placas);
        System.out.println("Área: " + df.format(r.area) + " m²");
        System.out.println("Custo: R$ " + df.format(r.custo));
        System.out.println("Payback: " + df.format(r.payback) + " anos");
        System.out.println("Lucro 25 anos: R$ " +
                df.format(r.lucro25Anos));
    }
}