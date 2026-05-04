public class JogadorEstadoFerido extends JogadorEstado {

    private JogadorEstadoFerido() {}
    private static JogadorEstadoFerido instance = new JogadorEstadoFerido();

    public static JogadorEstadoFerido getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Ferido";
    }

    public boolean curar(Jogador jogador) {
        jogador.setEstado(JogadorEstadoVivo.getInstance());
        return true;
    }

    public boolean morrer(Jogador jogador) {
        jogador.setEstado(JogadorEstadoMorto.getInstance());
        return true;
    }
}