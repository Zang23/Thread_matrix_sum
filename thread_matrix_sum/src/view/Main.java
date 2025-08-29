package view;

import controller.ThreadSoma;

public class Main {

	public static void main(String[] args) {
		int[][] matriz = new int[3][5];
		
		for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                matriz[i][j] = (int) (Math.random() * 20) + 1;
            }
        }
		
		for(int i = 0; i < 3; i++) {
			for(int j = 0; j < 5; j++) {
				StringBuffer buffer = new StringBuffer();
				buffer.append(" ").append(matriz[i][j]);
				System.out.print(buffer);
			}
			System.out.println();
		}
		
		
		for(int i = 0; i < 3; i++) {
			ThreadSoma tm = new ThreadSoma(matriz[i], i);
			tm.start();
			
		}
		
		
	}

}
