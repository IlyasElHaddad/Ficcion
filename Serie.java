
/**
 * <p>Clase que representa una serie con temporadas y capítulos.</p>
 */
public class Serie extends Titulo {
    int temporadas;
    int[] capitulosPorTemporada;
    int[] duracionEpisodios;

    public Serie(int id, String nombre, int temporadas,
                 int[] capitulosPorTemporada, int[] duracionEpisodios, String rutaImagen) {
        super(id, nombre, rutaImagen);
        this.temporadas = temporadas;
        this.capitulosPorTemporada = capitulosPorTemporada;
        this.duracionEpisodios = duracionEpisodios;
    }

    public int calcularDuracionTotal() {
        int total = 0;
        int temporadasConsideradas = Math.min(duracionEpisodios.length, capitulosPorTemporada.length);
        for (int i = 0; i < temporadasConsideradas; i++) {
            total += duracionEpisodios[i] * capitulosPorTemporada[i];
        }
        return total;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Temporadas: " + temporadas);
        System.out.print("Capitulos por temporada: ");
        for (int c : capitulosPorTemporada) System.out.print(c + " ");
        System.out.println();
        System.out.print("Duracion media por episodio: ");
        for (int d : duracionEpisodios) System.out.print(d + " ");
        System.out.println();
        System.out.println("Duración total aproximada: " + calcularDuracionTotal() + " minutos");
    }
}
