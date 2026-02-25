public class CalculoSolar {

    public static double calcularPotencia(double consumoMensal) {
        return consumoMensal / 120.0;
    }

    public static int calcularNumeroPlacas(double potencia) {
        return (int) Math.ceil(potencia / 0.55);
    }

    public static double calcularCusto(int numeroPlacas) {
        return numeroPlacas * 1200; // valor estimado por placa
    }

    public static double calcularPayback(double custo, double economiaMensal) {
        return custo / economiaMensal;
    }
}