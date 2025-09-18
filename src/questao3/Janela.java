package questao3;

public class Janela {
    private String tipoVidro;
    private boolean aberta;

    public Janela(String tipoVidro) {
        this.tipoVidro = tipoVidro;
        this.aberta = false;
    }

    public String getTipoVidro() {
        return tipoVidro;
    }

    public void setTipoVidro(String tipoVidro) {
        this.tipoVidro = tipoVidro;
    }

    public boolean isAberta() {
        return aberta;
    }

    public void abrir() {
        this.aberta = true;
    }

    public void fechar() {
        this.aberta = false;
    }
}


