public class RecomendacionPorGenero extends Recomendacion {
    String genero;

    public RecomendacionPorGenero(String titulo, String genero) {
        super(titulo);
        this.genero = genero;
    }

    @Override
    public String mostrar() {
        return "¡Si te gusta el género " + genero + ", prueba ver: " + titulo + " y ademas " + "Según tu genero favorito esta lista puede ser una buena recomendacion:\n" +
                "1. El principito\n" +
                "2. pinocho\n" +
                "3. La princesa Mononoke\n" +
                "4. Trollhunters: Rise of the Titans\n" +
                "5. Mas alla de la Luna\n" +
                "6. El castillo ambulante\n" +
                "7. Perdido en la montaña\n" +
                "8. Mi vecino tororo\n" +
                "9. Klaus\n" +
                "10. Godzilla 2";
    }
}