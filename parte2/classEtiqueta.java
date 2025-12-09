package parte2;

public class classEtiqueta {
    private String text; // Informacion que contendra el objeto
    private Boolean esEtiqueta; // permite determinar un componente de la instruccion
                                // es etiqueta o no

    public Boolean getEsEtiqueta() {
        return esEtiqueta;
    }

    public void setEsEtiqueta(Boolean esEtiqueta) {
        this.esEtiqueta = esEtiqueta;
    }

    public classEtiqueta() {
        this.text = "";
        this.esEtiqueta = false;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
