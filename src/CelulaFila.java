public class CelulaFila <E> {

    private E item;
    private CelulaFila<E> proximo;

    public CelulaFila(E item) {
        this.item = item;
        this.proximo = null;
    }

    public E getItem() {
        return item;
    }

    public void setItem(E item) {
        this.item = item;
    }

    public CelulaFila<E> getProximo() {
        return proximo;
    }

    public void setProximo(CelulaFila<E> proximo) {
        this.proximo = proximo;
    }
}