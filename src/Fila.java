public class Fila<E> {

    private CelulaFila<E> frente;
    private CelulaFila<E> tras;

    public Fila() {
        frente = null;
        tras = null;
    }

    public boolean vazia() {
        return frente == null;
    }

    // ENFILEIRAR
    public void enfileirar(E item) {

        CelulaFila<E> novaCelula = new CelulaFila<>(item);

        if (vazia()) {
            frente = novaCelula;
            tras = novaCelula;
        } else {
            tras.setProximo(novaCelula);
            tras = novaCelula;
        }
    }

    // DESENFILEIRAR
    public E desenfileirar() {

        if (vazia()) {
            throw new RuntimeException("Fila vazia!");
        }

        E item = frente.getItem();

        frente = frente.getProximo();

        if (frente == null) {
            tras = null;
        }

        return item;
    }

    // CONTAR OCORRÊNCIAS
    public int contarOcorrencias(E item) {

        int contador = 0;

        CelulaFila<E> aux = frente;

        while (aux != null) {

            if (aux.getItem().equals(item)) {
                contador++;
            }

            aux = aux.getProximo();
        }

        return contador;
    }

    // TAREFA 3
    public Fila<E> extrairLote(int numItens) {

        Fila<E> novaFila = new Fila<>();

        int contador = 0;

        while (!vazia() && contador < numItens) {

            novaFila.enfileirar(desenfileirar());

            contador++;
        }

        return novaFila;
    }

    @Override
    public String toString() {

        String resultado = "";

        CelulaFila<E> aux = frente;

        while (aux != null) {

            resultado += aux.getItem() + "\n";

            aux = aux.getProximo();
        }

        return resultado;
    }
}