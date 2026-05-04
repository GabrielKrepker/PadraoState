public abstract class JogadorEstado {

    public abstract String getEstado();

    public boolean tomarDano(Jogador jogador) { return false; }
    public boolean curar(Jogador jogador) { return false; }
    public boolean pegarPowerUp(Jogador jogador) { return false; }
    public boolean envenenar(Jogador jogador) { return false; }
    public boolean morrer(Jogador jogador) { return false; }
}