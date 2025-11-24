package entidades;

public class Jogador {
	public char escolha;
	
	public boolean verificador() {
		if(escolha == 'x' || escolha == 'o') {
			return false;
		} else {
			return true;
		}
	}
}
