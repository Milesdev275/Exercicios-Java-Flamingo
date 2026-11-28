package exercicio29.dominio;

/** Exercício 29: Verificar temperatura. */
public class Termometro {

	public double temperaturaAtual;

	public boolean passouDoLimite(double temperaturaLimite) {
		return temperaturaAtual > temperaturaLimite;
	}

}
