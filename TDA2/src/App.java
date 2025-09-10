import java.util.ArrayDeque;
import java.util.Deque;

public class App {
    public static void main(String[] args) throws Exception {
       Deque<String> historial = new ArrayDeque<>();
        
        historial.push("https://www.google.com");
        historial.push("https://www.wikipedia.org");
        historial.push("https://www.youtube.com/");
        System.out.println("Historial actual: \n" + historial);
        String paginaRetrocedida = historial.pop();
        System.out.println("Pagina anterior " + paginaRetrocedida);
      
        String paginaActual = historial.peek();
        System.out.println("Pagina actual: " + paginaActual);
        historial.push("https://www.github.com");
        System.out.println("Nueva pagina agregada");
        System.out.println("Historial completo:");
        for (String pagina : historial) {
            System.out.println(pagina);
        }
    }
}
