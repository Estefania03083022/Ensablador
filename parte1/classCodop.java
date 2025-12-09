package parte1;

public class classCodop {
    private String text;// Informacion que contendra el objeto
    private boolean esCodop;// permite determinar un componente de la instruccion
                            // es etiqueta o no

    public boolean getEsCodop() {
        return esCodop;
    }

    public void setEsCodop(boolean esCodop) {
        this.esCodop = esCodop;
    }

    public classCodop() {
        this.text = "";
        this.esCodop = false;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}