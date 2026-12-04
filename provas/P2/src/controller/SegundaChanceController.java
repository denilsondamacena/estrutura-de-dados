package controller;

import model.Pagina;
import model.estrutura.FilaFifo;

public class SegundaChanceController {
    private FilaFifo<Pagina> memoria = new FilaFifo<>();
    private int molduras;       // quantas paginas cabem na memoria
    private int ocupadas = 0;   // quantas paginas estao na memoria agora
    private int faltas = 0;     // quantas faltas de pagina ja ocorreram
    private Pagina ultimaVitima = null; // a pagina retirada no ultimo acesso (ou null)

    public SegundaChanceController(int molduras) {
        this.molduras = molduras;
    }


    // ========================= PROVA P2 =============================
  
    // MIOLO 1: procura a pagina na memoria dando UMA volta completa na fila.
    // Devolve a pagina encontrada (ou null). Ao terminar, a fila esta na mesma ordem.
    public Pagina procurar(int numero) {
        Pagina encontrada = null;
        for (int i = 0; i < ocupadas; i++) {
            Pagina atual = memoria.dequeue();
            if (atual.getNumero() == numero) {
                encontrada = atual;
            }
            memoria.enqueue(atual);
        }
        return encontrada;
    }

    // MIOLO 2: escolhe a vitima pela segunda chance e a retira da fila.
    // Frente com R = 1: zera o R e manda para o fim. Frente com R = 0: e a vitima.
    public Pagina escolherVitima() {
        while (true) {
            Pagina atual = memoria.dequeue();
            if (atual.isReferenciada()) {
                atual.setReferenciada(false);
                memoria.enqueue(atual);
            } else {
                return atual;
            }
        }
    }

    // MIOLO 3: um acesso a pagina. Devolve true se houve falta de pagina.
    public boolean acessar(int numero) {
        ultimaVitima = null;

        Pagina pag = procurar(numero);
        if (pag != null) {
            pag.setReferenciada(true);
            return false;
        }

        faltas++;
        if (ocupadas == molduras) {
            ultimaVitima = escolherVitima();
            ocupadas--;
        }

        Pagina nova = new Pagina(numero);
        memoria.enqueue(nova);
        ocupadas++;
        return true;
    }


    // ========================= PROVA P2 =============================

  
    // ---- daqui para baixo: metodos do controller ----

    public void carregar(Pagina... paginas) {
        for (Pagina p : paginas) {
            if (p != null && ocupadas < molduras) {
                memoria.enqueue(p);
                ocupadas++;
            }
        }
    }

    public int getFaltas() {
        return faltas;
    }

    public int getOcupadas() {
        return ocupadas;
    }

    public Pagina getUltimaVitima() {
        return ultimaVitima;
    }

    public String memoria() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < ocupadas; i++) {
            Pagina atual = memoria.dequeue();
            if (i > 0) {
                sb.append(",");
            }
            sb.append(atual.toString());
            memoria.enqueue(atual);
        }
        sb.append("]");
        return sb.toString();
    }

    public String simular(int[] acessos) {
        StringBuilder sb = new StringBuilder();
        sb.append("molduras: ").append(molduras).append("\n");

        for (int num : acessos) {
            boolean falta = acessar(num);
            sb.append("acesso ")
              .append(num)
              .append(" -> ")
              .append(falta ? "FALTA" : "acerto")
              .append("    memoria = ")
              .append(memoria())
              .append("\n");
        }

        sb.append("total de faltas: ").append(faltas);
        return sb.toString();
    }
}
