//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


/*  Si no usas Override al sobrescribir un metodo en Java, no habrá verificación de errores y podrías cometer fallos sin darte cuenta.
 Por ejemplo, si te equivocas al escribir el nombre del metodo o sus parámetros, Java lo considerará un metodo nuevo en lugar de una sobrescritura,
 lo que puede hacer que tu programa no funcione como esperabas. Además, si la clase padre cambia en el futuro, no recibirás advertencias y el error
 solo aparecerá al ejecutar el código. Usar Override evita estos problemas, ya que obliga a Java a comprobar que el metodo existe en la superclase
 o interfaz, asegurando que la sobrescritura sea correcta. En resumen: siempre usa Override para evitar errores silenciosos y mantener tu código seguro.
*/

public class Main {
    public static void main(String[] args) {
        Recomendacion rec1 = new Recomendacion("Interestelar");
        Recomendacion rec2 = new RecomendacionPorGenero("Spider-Man", "Animación");
        Recomendacion rec3 = new RecomendacionPopular("Oppenheimer", 1);
        Recomendacion rec4 = new RecomendacionPorEdad("Lista de peliculas que te pueden interesar segun tu edad");

        Daschboard menu = new Daschboard();

        menu.mostrarElemento(rec1.mostrar());
        menu.mostrarElemento(rec2.mostrar());
        menu.mostrarElemento(rec3.mostrar());
        menu.mostrarElemento(rec4.mostrar());
    }
}