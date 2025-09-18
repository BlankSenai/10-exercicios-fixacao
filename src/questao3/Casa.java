package questao3;

public class Casa {
    private final Porta porta;
    private final Janela janela;
    private final Telhado telhado;

    public Casa(String materialPorta, String tipoVidroJanela, String materialTelhado, String corTelhado) {
        this.porta = new Porta(materialPorta);
        this.janela = new Janela(tipoVidroJanela);
        this.telhado = new Telhado(materialTelhado, corTelhado);
    }

    public Porta getPorta() {
        return porta;
    }

    public Janela getJanela() {
        return janela;
    }

    public Telhado getTelhado() {
        return telhado;
    }

    public String descrever() {
        return "Casa com porta de " + porta.getMaterial() +
               ", janela de vidro " + janela.getTipoVidro() +
               ", telhado de " + telhado.getMaterial() + " na cor " + telhado.getCor();
    }
}


