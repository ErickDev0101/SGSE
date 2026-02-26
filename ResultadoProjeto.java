public class ResultadoProjeto {

    public double potencia;
    public int placas;
    public double custo;
    public double area;
    public double payback;
    public double lucro25Anos;

    public ResultadoProjeto(double potencia,
                            int placas,
                            double custo,
                            double area,
                            double payback,
                            double lucro25Anos) {

        this.potencia = potencia;
        this.placas = placas;
        this.custo = custo;
        this.area = area;
        this.payback = payback;
        this.lucro25Anos = lucro25Anos;
    }
}