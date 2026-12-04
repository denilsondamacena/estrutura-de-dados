package model.estrutura;

public class MensageriaCircular {
    private No<Pagina> leitura = null;   
    private No<Pagina> escrita = null;   
    private int total = 0;               
    private int janelaLeitura = 0;       

    public int total() {
        return this.total;
    }

    public int janelaLeitura() {
        return this.janelaLeitura;
    }

    public int janelaEscrita() {
        return this.total - this.janelaLeitura;
    }

    public void adicionar(Pagina pagina) {
        if (this.total == 0) {
            No<Pagina> novo = new No<>(pagina);
            novo.setProximo(novo);
            novo.setAnterior(novo);
            this.leitura = novo;
            this.escrita = novo;
            this.total = 1;

        } else if (this.janelaEscrita() == 0) {
            No<Pagina> novo = new No<>(pagina);
            No<Pagina> anterior = this.escrita.getAnterior();

            novo.setAnterior(anterior);
            novo.setProximo(this.escrita);
            anterior.setProximo(novo);
            this.escrita.setAnterior(novo);

            this.total++;

        } else {
            this.escrita.setValor(pagina);
            this.escrita = this.escrita.getProximo();
        }

        this.janelaLeitura++;
    }

    public Pagina ler() throws IllegalStateException {
        Pagina pagina = null;

        if (this.janelaLeitura > 0) {
            pagina = this.leitura.getValor();

            if (pagina.getProcessado()) {
                throw new IllegalStateException("Atividade executada em duplicidade: ID=" + pagina.getId());
            }

            pagina.setProcessado(true);
            this.leitura = this.leitura.getProximo();
            this.janelaLeitura--;
        }

        if (this.janelaLeitura < 10) {
            this.carregar();
        }

        return pagina;
    }

    private void carregar() {
        Pagina[] lote = Pagina.carregar();
        for (int i = 0; i < lote.length; i++) {
            this.adicionar(lote[i]);
        }
    }
}
