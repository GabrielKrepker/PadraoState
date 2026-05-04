public class JogadorEstadoInvencivel extends JogadorEstado {

    private JogadorEstadoInvencivel() {}
    private static JogadorEstadoInvencivel instance = new JogadorEstadoInvencivel();

    public static JogadorEstadoInvencivel getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Invencivel";
    }

    public boolean tomarDano(Jogador jogador) {
        return false;
    }

    public boolean curar(Jogador jogador) {
        jogador.setEstado(JogadorEstadoVivo.getInstance());
        return true;
    }
}