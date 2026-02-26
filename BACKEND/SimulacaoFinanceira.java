package BACKEND;
public class SimulacaoFinanceira {

    public static double simular25Anos(Cliente cliente,
                                       ModuloSolar modulo,
                                       int placas) {

        double hsp = RegiaoSolar.obterHSP(cliente.estado);
        double eficiencia = CalculadoraSolar.calcularEficienciaReal(cliente);
        double valorKwh = RegiaoSolar.obterValorKwh(cliente.estado);

        double potenciaTotal = placas * modulo.potenciaKWp;
        double economiaAcumulada = 0;

        for (int ano = 1; ano <= 25; ano++) {

            double fatorDegradacao =
                    Math.pow((1 - modulo.degradacaoAnual), ano - 1);

            double geracaoAnual =
                    potenciaTotal * hsp * 365 * eficiencia * fatorDegradacao;

            double economiaAnual = geracaoAnual * valorKwh;

            economiaAcumulada += economiaAnual;
        }

        return economiaAcumulada;
    }
}