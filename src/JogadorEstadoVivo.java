public class JogadorEstadoVivo extends JogadorEstado {

    private JogadorEstadoVivo() {}
    private static JogadorEstadoVivo instance = new JogadorEstadoVivo();

    public static JogadorEstadoVivo getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Vivo";
    }

    public boolean tomarDano(Jogador jogador) {
        jogador.setEstado(JogadorEstadoFerido.getInstance());
        return true;
    }

    public boolean envenenar(Jogador jogador) {
        jogador.setEstado(JogadorEstadoEnvenenado.getInstance());
        return true;
    }

    public boolean pegarPowerUp(Jogador jogador) {
        jogador.setEstado(JogadorEstadoInvencivel.getInstance());
        return true;
    }

    public boolean morrer(Jogador jogador) {
        jogador.setEstado(JogadorEstadoMorto.getInstance());
        return true;
    }
}