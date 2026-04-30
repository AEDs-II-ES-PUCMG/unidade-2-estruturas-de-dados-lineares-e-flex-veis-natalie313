import java.util.NoSuchElementException;

public class Pilha<E> {

	private Celula<E> topo;
	private Celula<E> fundo;

	public Pilha() {

		Celula<E> sentinela = new Celula<E>();
		fundo = sentinela;
		topo = sentinela;

	}

	public boolean vazia() {
		return fundo == topo;
	}

	public void empilhar(E item) {

		topo = new Celula<E>(item, topo);
	}

	public E desempilhar() {

		E desempilhado = consultarTopo();
		topo = topo.getProximo();
		return desempilhado;

	}

	public E consultarTopo() {

		if (vazia()) {
			throw new NoSuchElementException("Nao há nenhum item na pilha!");
		}

		return topo.getItem();
	}

	/**
	 * Cria e devolve uma nova pilha contendo os primeiros numItens elementos
	 * do topo da pilha atual.
	 * 
	 * Os elementos são mantidos na mesma ordem em que estavam na pilha original.
	 * Caso a pilha atual possua menos elementos do que o valor especificado,
	 * uma exceção será lançada.
	 *
	 * @param numItens o número de itens a serem copiados da pilha original.
	 * @return uma nova instância de Pilha<E> contendo os numItens primeiros
	 *         elementos.
	 * @throws IllegalArgumentException se a pilha não contém numItens elementos.
	 */
	public Pilha<E> subPilha(int numItens) {
		if (vazia()) {
			throw new NoSuchElementException("A pilha está vazia");
		}

		Pilha<E> aux = new Pilha<>();
		Pilha<E> resultado = new Pilha<>();

		for (int i = 0; i < numItens; i++) { //retira a pilha original
			aux.empilhar(this.desempilhar());
		}

		while (!aux.vazia()) { //devolve montando a nova
			E elemento = aux.desempilhar();
			this.empilhar(elemento); // volta a original
			resultado.empilhar(elemento); // resultado
		}
		return resultado;
	}

	/*
	 * MÉTODO DE IMPRIMIR A PILHA
	 * ESSE MÉTODO RETORNA AO CONTRARIO, OU SEJA, O PRIMEIRO ELEMENTO QUE EU INSERI
	 * VIRA O ÚLTIMO.
	 */
	void imprimir() {
		if (vazia()) {
			throw new NoSuchElementException("A pilha está vazia");
		}

		Celula<E> aux = topo; // variavel auxiliar.
		while (aux != fundo) {
			System.out.println(aux.getItem());
			aux = aux.getProximo(); // pula pro próximo elemento.
		}
	}

	/*
	 * IMPRIMIR NO FORMATO CERTO.
	 * MÉTODO CERTO: AUXILIA NA CONSTRUÇÃO DE IMPRIMIR DE FORMA CERTA.
	 * MÉTODO imprimi_certo: IMPRIMIR
	 */
	void certo(Celula<E> atual) {
		if (atual != fundo) {
			certo(atual.getProximo());
			System.out.println(atual.getItem());
		}
	}

	void imprimi_certo() {
		if (vazia()) {
			throw new NoSuchElementException("A pilha está vazia");
		}
		Celula<E> atual = topo;
		certo(atual);
	}

}