public class JogadorEstadoMorto extends JogadorEstado {

    private JogadorEstadoMorto() {}
    private static JogadorEstadoMorto instance = new JogadorEstadoMorto();

    public static JogadorEstadoMorto getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Morto";
    }
}