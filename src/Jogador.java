public class Jogador {

    private String nome;
    private JogadorEstado estado;

    public Jogador() {
        this.estado = JogadorEstadoVivo.getInstance();
    }

    public void setEstado(JogadorEstado estado) {
        this.estado = estado;
    }

    public boolean tomarDano() {
        return estado.tomarDano(this);
    }

    public boolean curar() {
        return estado.curar(this);
    }

    public boolean pegarPowerUp() {
        return estado.pegarPowerUp(this);
    }

    public boolean envenenar() {
        return estado.envenenar(this);
    }

    public boolean morrer() {
        return estado.morrer(this);
    }

    public String getNomeEstado() {
        return estado.getEstado();
    }

    public JogadorEstado getEstado() {
        return estado;
    }
}