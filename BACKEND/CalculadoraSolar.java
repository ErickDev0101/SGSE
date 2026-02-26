package BACKEND;
public class CalculadoraSolar {

    public static double calcularEficienciaReal(Cliente cliente) {
        double eficiencia = 0.80;
        switch (cliente.nivelAmbiente) {
            case POEIRA:
                eficiencia -= 0.03;
                break;
            case CALOR:
                eficiencia -= 0.02;
                break;
            case POEIRA_CALOR:
                eficiencia -= 0.05;
                break;
            case NORMAL:
            default:
                break;
        }
        return eficiencia;
    }

    public static double calcularPotenciaNecessaria(Cliente cliente) {
        double hsp = RegiaoSolar.obterHSP(cliente.estado);
        double eficiencia = calcularEficienciaReal(cliente);
        return cliente.consumoMensal / (hsp * 30 * eficiencia);
    }

    public static int calcularQuantidadePlacas(double potenciaFinal, ModuloSolar modulo) {
        return (int) Math.ceil(potenciaFinal / modulo.potenciaKWp);
    }

    public static double calcularCusto(int placas, ModuloSolar modulo) {
        return placas * modulo.preco;
    }

    public static double calcularAreaTotal(int placas, ModuloSolar modulo) {
        return placas * modulo.area;
    }

    public static double calcularPayback(double custo, double economiaMensal) {
        return custo / (economiaMensal * 12);
    }

    public static ResultadoProjeto calcularProjeto(Cliente cliente, ModuloSolar modulo) {
        // Renomeando para bater com o return final
        double potenciaNecessaria = calcularPotenciaNecessaria(cliente) * 1.10;
        int quantidadePlacas = calcularQuantidadePlacas(potenciaNecessaria, modulo);
        double custoTotal = calcularCusto(quantidadePlacas, modulo);
        double areaTotal = calcularAreaTotal(quantidadePlacas, modulo);
        
        // Criando as variáveis que faltavam para o return
        double tarifaKwh = RegiaoSolar.obterValorKwh(cliente.estado);
        String regiao = cliente.estado;
        double fatorDegradacao = 0.007; // Valor exemplo (0.7% ao ano)
        
        double economiaAnual = (cliente.consumoMensal * 12) * tarifaKwh;
        double geracaoAnual = (potenciaNecessaria * RegiaoSolar.obterHSP(regiao) * 30 * 12) * 0.80;

        double economiaMensal = cliente.consumoMensal * tarifaKwh;
        double payback = calcularPayback(custoTotal, economiaMensal);

        double economia25 = SimulacaoFinanceira.simular25Anos(cliente, modulo, quantidadePlacas);
        double lucro25Anos = economia25 - custoTotal;

        return new ResultadoProjeto(
                potenciaNecessaria,
                quantidadePlacas,
                areaTotal,
                custoTotal,
                payback,
                lucro25Anos,
                geracaoAnual,
                economiaAnual,
                tarifaKwh,
                regiao,
                fatorDegradacao
        );
    } 
} // Chave de fechamento da classe adicionada aqui