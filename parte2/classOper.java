package parte2;

public class classOper {
    private String text; // Informacion que contendra el objeto
    private Boolean esOperando; // permite determinar un componente de la instruccion
    private String Taman; //Espacio en bytes del operando
    private String tipoOper; //Tipo de operando

    public Boolean getEsOperando() {
        return esOperando;
    }

    public void setEsOperando(Boolean esOper) {
        this.esOperando = esOper;
    }

    // es etiqueta o no
    public classOper() {
        this.text = "";
        this.esOperando = false;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
    public void setTaman(String tam)
    {
        this.Taman = tam;
    }
    public String getTaman()
    {
        return Taman;
    }
    public void setTipoOper(String tipo)
    {
        this.tipoOper = tipo;
    }
    public String getTipoOper()
    {
        return tipoOper;
    }
    
}
