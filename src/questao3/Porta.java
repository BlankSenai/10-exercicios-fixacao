package questao3;

public class Porta {
    private String material;
    private boolean aberta;

    public Porta(String material) {
        this.material = material;
        this.aberta = false;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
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


