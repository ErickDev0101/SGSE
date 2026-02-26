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

        return cliente.consumoMensal /
                (hsp * 30 * eficiencia);
    }

    public static int calcularQuantidadePlacas(double potenciaFinal,
                                               ModuloSolar modulo) {

        return (int) Math.ceil(potenciaFinal /
                modulo.potenciaKWp);
    }

    public static double calcularCusto(int placas,
                                       ModuloSolar modulo) {

        return placas * modulo.preco;
    }

    public static double calcularAreaTotal(int placas,
                                           ModuloSolar modulo) {

        return placas * modulo.area;
    }

    public static double calcularPayback(double custo,
                                         double economiaMensal) {

        return custo / (economiaMensal * 12);
    }

    public static ResultadoProjeto calcularProjeto(
            Cliente cliente,
            ModuloSolar modulo) {

        double potencia = calcularPotenciaNecessaria(cliente);
        double potenciaFinal = potencia * 1.10;

        int placas = calcularQuantidadePlacas(potenciaFinal, modulo);
        double custo = calcularCusto(placas, modulo);
        double area = calcularAreaTotal(placas, modulo);

        double economiaMensal =
                cliente.consumoMensal *
                RegiaoSolar.obterValorKwh(cliente.estado);

        double payback =
                calcularPayback(custo, economiaMensal);

        double economia25 =
                SimulacaoFinanceira.simular25Anos(
                        cliente, modulo, placas);

        double lucro = economia25 - custo;

        return new ResultadoProjeto(
                potenciaFinal,
                placas,
                custo,
                area,
                payback,
                lucro);
    }
}