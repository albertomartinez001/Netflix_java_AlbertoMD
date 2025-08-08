public class RecomendacionPorEdad extends Recomendacion {

    int ranking;

    public RecomendacionPorEdad(String titulo) {
        super(titulo);

    }

    @Override
    public String mostrar() {
        return "Según tu edad, estas pueden ser una gran recomendación:\n" +
                "1. Batman\n" +
                "2. Happy Gilmore\n" +
                "3. La culpa no es mía\n" +
                "4. Equipaje de mano\n" +
                "5. De vuelta a la acción\n" +
                "6. Algo embarazada\n" +
                "7. Perdido en la montaña\n" +
                "8. Las 3 Hijas\n" +
                "9. La liberación\n" +
                "10. Godzilla Minus One";
    }
}