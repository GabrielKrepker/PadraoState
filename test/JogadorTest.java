import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JogadorTest {

    @Test
    void deveIniciarVivo() {
        Jogador jogador = new Jogador();
        assertEquals("Vivo", jogador.getNomeEstado());
    }

    @Test
    void deveFicarFeridoAoTomarDano() {
        Jogador jogador = new Jogador();
        jogador.tomarDano();
        assertEquals("Ferido", jogador.getNomeEstado());
    }

    @Test
    void deveMorrerQuandoFeridoETomarDano() {
        Jogador jogador = new Jogador();
        jogador.tomarDano();
        jogador.morrer();
        assertEquals("Morto", jogador.getNomeEstado());
    }

    @Test
    void deveFicarInvencivelAoPegarPowerUp() {
        Jogador jogador = new Jogador();
        jogador.pegarPowerUp();
        assertEquals("Invencivel", jogador.getNomeEstado());
    }

    @Test
    void naoDeveTomarDanoQuandoInvencivel() {
        Jogador jogador = new Jogador();
        jogador.pegarPowerUp();
        boolean resultado = jogador.tomarDano();
        assertFalse(resultado);
        assertEquals("Invencivel", jogador.getNomeEstado());
    }

    @Test
    void deveCurarDeEnvenenadoParaVivo() {
        Jogador jogador = new Jogador();
        jogador.envenenar();
        jogador.curar();
        assertEquals("Vivo", jogador.getNomeEstado());
    }
}