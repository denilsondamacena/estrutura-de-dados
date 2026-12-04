package model.estrutura;

public class FilaFifo<T> {
    private No<T> inicio;
    private No<T> fim;
    private int tamanho;

    public FilaFifo() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void enqueue(T elemento) {
        No<T> novoNo = new No<>(elemento);
        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.setProximo(novoNo);
            fim = novoNo;
        }
        tamanho++;
    }

    public T dequeue() {
        if (estaVazia()) {
            return null;
        }
        T dadoRemovido = inicio.getDado();
        inicio = inicio.getProximo();
        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return dadoRemovido;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        No<T> atual = inicio;
        while (atual != null) {
            sb.append(atual.getDado());
            if (atual.getProximo() != null) {
                sb.append(",");
            }
            atual = atual.getProximo();
        }
        sb.append("]");
        return sb.toString();
    }
}
