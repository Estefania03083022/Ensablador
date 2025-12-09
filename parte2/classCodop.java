package parte2;

public class classCodop {
    private String text;// Informacion que contendra el objeto
    private String direct; //Almacena la directiva de un mnemonico
    private String taman; //Almacena el tamaño del comando segun el operando
    private boolean esCodop;// permite determinar un componente de la instruccion
                            // es etiqueta o no
    private String tamDir; //Almacena el tamaño de la directiva
    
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
    public String getDirect() {
        return direct;
    }

    public void setDirect(String dir) {
        this.direct = dir;
    }
    public void setTaman(String tam)
    {
        this.taman = tam;
    }
    public String getTaman()
    {
        return taman;
    }
    public void setTamDir(String tam)
    {
        this.tamDir = tam;
    }
    public String getTamDir()
    {
        return tamDir;
    }
}