public class RecomendacionPopular extends Recomendacion {

    int ranking;

    public RecomendacionPopular(String titulo, int ranking) {
        super(titulo);
        this.ranking = ranking;
    }
/*  Si no usas Override al sobrescribir un metodo en Java, no habrá verificación de errores y podrías cometer fallos sin darte cuenta.
 Por ejemplo, si te equivocas al escribir el nombre del metodo o sus parámetros, Java lo considerará un metodo nuevo en lugar de una sobrescritura,
 lo que puede hacer que tu programa no funcione como esperabas. Además, si la clase padre cambia en el futuro, no recibirás advertencias y el error
 solo aparecerá al ejecutar el código. Usar Override evita estos problemas, ya que obliga a Java a comprobar que el metodo existe en la superclase
 o interfaz, asegurando que la sobrescritura sea correcta. En resumen: siempre usa Override para evitar errores silenciosos y mantener tu código seguro.
*/
    @Override
    public String mostrar() {
        String popular1=titulo;
        return titulo + " está en el top " + ranking + " de esta semana. ¡" +
                "No te lo pierdas. Si te interesa saber cual es nuestro Top 10 aca lo tienes:"
                + "\n\n *Top 10 Películas Mas vistas este Mes*\n\n" +
                "1. "+ titulo + "\n" +
                "2. Interestelar\n" +
                "3. Parasite\n" +
                "4. El Señor de los Anillos\n" +
                "5. Toy Story\n" +
                "6. Pulp Fiction\n" +
                "7. Forrest Gump\n" +
                "8. El Laberinto del Fauno\n" +
                "9. Whiplash\n" +
                "10. Coco\n\n" +
                "El mejor Top para empezar el dia";

    }
}