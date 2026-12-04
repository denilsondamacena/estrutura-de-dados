package controller;

import model.estrutura.MensageriaCircular;
import model.estrutura.Pagina;

public class MensageriaController {

    public MensageriaController() {
        super();
    }

    public String teste() throws Exception {
        MensageriaCircular fila = new MensageriaCircular();
        StringBuilder saida = new StringBuilder();

        for (int i = 1; i <= 40; i++) {
            Pagina p = fila.ler();
            String id = (p == null) ? "null" : "id=" + p.getId();

            saida.append("ler -> ")
                 .append(id)
                 .append(" | janelaLeitura=")
                 .append(fila.janelaLeitura())
                 .append(" | totalNos=")
                 .append(fila.total())
                 .append("\n");
        }

        return saida.toString();
    }
}
