package controller;

public class ThreadSoma extends Thread{

	private int[] linha;
	private int idLinha;
	
	public ThreadSoma(int[] linha, int idLinha) {
		this.linha = linha;
		this.idLinha = idLinha;
	}
	
	public void run() {
		int soma = somaLinha(linha);
		StringBuffer buffer = new StringBuffer();
		buffer.append("Linha: ").append(idLinha+1).append(" - ").append("Soma: ").append(soma);
		System.out.println(buffer);
	}

	private int somaLinha(int[] linha) {
		int soma = 0;
		
		for(int i : linha) {
			soma += i;
		}
		
		return soma;
	}
}
