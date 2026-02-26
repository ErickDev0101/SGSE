package BACKEND;
public class ModuloSolar {

    public String nome;
    public double potenciaKWp;
    public double preco;
    public double area;
    public double eficiencia;
    public double degradacaoAnual;

    public ModuloSolar(String nome, double potenciaKWp,
                       double preco, double area,
                       double eficiencia,
                       double degradacaoAnual) {

        this.nome = nome;
        this.potenciaKWp = potenciaKWp;
        this.preco = preco;
        this.area = area;
        this.eficiencia = eficiencia;
        this.degradacaoAnual = degradacaoAnual;
    }
}