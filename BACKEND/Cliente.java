package BACKEND;
public class Cliente {

    public String nome;
    public String cpf;
    public double consumoMensal;
    public String estado;
    public NivelAmbiente nivelAmbiente;

    public Cliente(String nome,
                   String cpf,
                   double consumoMensal,
                   String estado,
                   NivelAmbiente nivelAmbiente) {

        this.nome = nome;
        this.cpf = cpf;
        this.consumoMensal = consumoMensal;
        this.estado = estado;
        this.nivelAmbiente = nivelAmbiente;
    }
}