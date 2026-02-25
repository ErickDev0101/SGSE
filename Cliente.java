public class Cliente {

    private String nome;
    private String cpf;
    private String endereco;
    private double consumoMensal;

    public Cliente(String nome, String cpf, String endereco, double consumoMensal) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.consumoMensal = consumoMensal;
    }

    public double getConsumoMensal() {
        return consumoMensal;
    }

    public String getNome() {
        return nome;
    }
}