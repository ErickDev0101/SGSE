public class Simulacao {

    private Cliente cliente;
    private double potencia;
    private int numeroPlacas;
    private double custo;
    private double payback;

    public Simulacao(Cliente cliente) {

        this.cliente = cliente;

        this.potencia = CalculoSolar.calcularPotencia(cliente.getConsumoMensal());
        this.numeroPlacas = CalculoSolar.calcularNumeroPlacas(potencia);
        this.custo = CalculoSolar.calcularCusto(numeroPlacas);

        double economia = cliente.getConsumoMensal() * 0.95; 
        this.payback = CalculoSolar.calcularPayback(custo, economia);
    }

    public void mostrarResultado() {
        System.out.println("===== RESULTADO DA SIMULAÇÃO =====");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Potência necessária: " + potencia + " kWp");
        System.out.println("Número de placas: " + numeroPlacas);
        System.out.println("Custo estimado: R$ " + custo);
        System.out.println("Payback estimado: " + payback + " meses");
    }
}