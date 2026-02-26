package BACKEND;
public class RegiaoSolar {

    public static double obterHSP(String estado) {

        estado = estado.toUpperCase();

        // NORTE
        if (estado.matches("AM|PA|AC|RO|RR|AP|TO")) {
            return 5.5;
        }

        // NORDESTE
        if (estado.matches("BA|CE|PE|RN|PB|AL|SE|MA|PI")) {
            return 5.8;
        }

        // CENTRO-OESTE
        if (estado.matches("MT|MS|GO|DF")) {
            return 5.6;
        }

        // SUDESTE
        if (estado.matches("SP|MG|RJ|ES")) {
            return 5.1;
        }

        // SUL
        if (estado.matches("PR|SC|RS")) {
            return 4.6;
        }

        return 5.0;
    }

    public static double obterValorKwh(String estado) {

        estado = estado.toUpperCase();

        if (estado.matches("AM|PA|AC|RO|RR|AP|TO")) return 0.95;
        if (estado.matches("BA|CE|PE|RN|PB|AL|SE|MA|PI")) return 0.90;
        if (estado.matches("MT|MS|GO|DF")) return 0.92;
        if (estado.matches("SP|MG|RJ|ES")) return 0.98;
        if (estado.matches("PR|SC|RS")) return 0.85;

        return 0.95;
    }
}