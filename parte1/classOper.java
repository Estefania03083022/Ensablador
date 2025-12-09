package parte1;

public class classOper {
    private String text; // Informacion que contendra el objeto
    private Boolean esEtiqueta; // permite determinar un componente de la instruccion

    public Boolean getEsEtiqueta() {
        return esEtiqueta;
    }

    public void setEsEtiqueta(Boolean esEtiqueta) {
        this.esEtiqueta = esEtiqueta;
    }

    // es etiqueta o no
    public classOper() {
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
