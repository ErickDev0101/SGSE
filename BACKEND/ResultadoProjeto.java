package BACKEND;
public class ResultadoProjeto {

    public double potencia;
    public int placas;
    public double area;
    public double custo;
    public double payback;
    public double lucro25Anos;

    // NOVOS CAMPOS
    public double geracaoAnual;
    public double economiaAnual;
    public double tarifaKwh;
    public String regiao;
    public double fatorDegradacao;

    public ResultadoProjeto(double potencia,
                            int placas,
                            double area,
                            double custo,
                            double payback,
                            double lucro25Anos,
                            double geracaoAnual,
                            double economiaAnual,
                            double tarifaKwh,
                            String regiao,
                            double fatorDegradacao) {

        this.potencia = potencia;
        this.placas = placas;
        this.area = area;
        this.custo = custo;
        this.payback = payback;
        this.lucro25Anos = lucro25Anos;
        this.geracaoAnual = geracaoAnual;
        this.economiaAnual = economiaAnual;
        this.tarifaKwh = tarifaKwh;
        this.regiao = regiao;
        this.fatorDegradacao = fatorDegradacao;
    }
}