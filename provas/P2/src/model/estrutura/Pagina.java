package model.estrutura;

public class Pagina {
    private int numero;
    private boolean referenciada;

    public Pagina(int numero) {
        this.numero = numero;
        this.referenciada = false;
    }

    public int getNumero() {
        return numero;
    }

    public boolean isReferenciada() {
        return referenciada;
    }

    public void setReferenciada(boolean referenciada) {
        this.referenciada = referenciada;
    }

    @Override
    public String toString() {
        return numero + "(" + (referenciada ? 1 : 0) + ")";
    }
}
