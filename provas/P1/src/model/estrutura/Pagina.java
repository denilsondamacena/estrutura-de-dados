package model.estrutura;

public class Pagina {
    private String id = "";
    private String script = "/umscript.py";
    private String input = "{}";
    private boolean processado = false;

    public Pagina() {
        super();
    }

    public Pagina(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getScript() {
        return script;
    }

    public void setScript(String script) {
        this.script = script;
    }

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }

    public boolean getProcessado() {
        return processado;
    }

    public void setProcessado(boolean processado) {
        this.processado = processado;
    }

    private static int contadorGeral = 0;

    public static Pagina[] carregar() {
        Pagina[] lote = new Pagina[15];
        for (int i = 0; i < lote.length; i++) {
            contadorGeral++;
            lote[i] = new Pagina(String.valueOf(contadorGeral));
        }
        return lote;
    }
}
