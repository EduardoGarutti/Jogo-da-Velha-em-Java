package Principal;

import java.util.Scanner;

import entidades.Jogador;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		char[][] matriz = new char[3][3];
		boolean condicao = true;
		
		Jogador[] jogador = {new Jogador(), new Jogador()};
		int jogadas = 0;
		
		
		iniciarMatriz(matriz);
		
		while(condicao) {
			mostrarMatriz(matriz);
			
			for(int i =0; i<jogador.length; i++) {
				jogadas++;
				System.out.printf("Jogadaor %d: \n",(i+1));
				while(preencherMatriz(matriz, sc, jogador[i]));
				
				mostrarMatriz(matriz);	
				
				condicao = resultado(matriz);
				
				if(condicao) {
				} else {
					System.out.println("Jogador "+(i+1)+ " Ganhou!");
					break;
				}
				if (jogadas == 9) {
					System.out.println("Velha!");
					condicao = false;
					break;
				}
			}
			
		}	
		sc.close();
	}
	
	private static boolean resultado(char[][] matriz) {
	    for (int i = 0; i < matriz.length; i++) {
	        if (matriz[0][i] != '-' && matriz[0][i] == matriz[1][i] && matriz[1][i] == matriz[2][i]) {
	            return false; 
	        }
	        if (matriz[i][0] != '-' && matriz[i][0] == matriz[i][1] && matriz[i][1] == matriz[i][2]) {
	            return false; 
	        }
	    }
	    if (matriz[0][0] != '-' && matriz[0][0] == matriz[1][1] && matriz[1][1] == matriz[2][2]) {
	        return false; 
	    }
	    if (matriz[0][2] != '-' && matriz[0][2] == matriz[1][1] && matriz[1][1] == matriz[2][0]) {
	        return false;
	    }

	    return true; 
	}
	public static void mostrarMatriz(char matriz[][]) {
		System.out.println("  0 1 2" );
		for(int i=0; i<matriz.length; i++) {
			System.out.print(i+ " ");
			for(int j=0; j<matriz.length; j++) {
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println();
	}
	
	public static void iniciarMatriz(char matriz[][]) {
		for(int i=0; i<matriz.length; i++) {
			for(int j=0; j<matriz.length; j++) {
				matriz[i][j] = '-';
			}
		}
	}
	
	public static boolean verificaPosicao(char posicao) {
		if(posicao != '-') {
			return true;
		} else {
			return false;
		}
	}
	
	public static boolean preencherMatriz(char matriz[][], Scanner sc, Jogador jogador) {
		System.out.println("Qual posição voce pretende jogar?");
		int x = sc.nextInt(); int y = sc.nextInt();
		
		while(x > matriz.length ||x < 0 || y<0 || y > matriz.length) {
			System.out.println("Posição inadequada! infome novamente: ");
			x = sc.nextInt(); y = sc.nextInt();
		}
		
		while(verificaPosicao(matriz[x][y])) {
			System.out.println("matriz já preenchida nessa posição!");
			return true;
		}
		
		System.out.println("escolha (x | o)");
		jogador.escolha = sc.next().charAt(0);
		jogador.escolha = Character.toLowerCase(jogador.escolha);
		
		while(jogador.verificador()) {
			System.out.println("Character invalido! informe novamente: ");
			jogador.escolha = sc.next().charAt(0);
		}
		matriz[x][y] = jogador.escolha;
		return false;
	}
}
