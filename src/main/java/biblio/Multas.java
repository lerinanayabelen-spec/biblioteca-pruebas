package biblio;

public class Multas {

    public static int multa(int diasRetraso) {
        if (diasRetraso < 0) {
            throw new IllegalArgumentException("Días no válidos");
        }
        if (diasRetraso == 0) {
            return 0;
        }
        if (diasRetraso <= 7) {
            return 2;
        }
        if (diasRetraso <= 30) {
            return 5;
        }
        return 10;
    }
}
