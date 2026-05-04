public class JogadorEstadoEnvenenado extends JogadorEstado {

    private JogadorEstadoEnvenenado() {}
    private static JogadorEstadoEnvenenado instance = new JogadorEstadoEnvenenado();

    public static JogadorEstadoEnvenenado getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Envenenado";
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