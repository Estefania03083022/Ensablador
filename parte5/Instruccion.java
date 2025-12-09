/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parte5;

import java.util.ArrayList;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author er382
 */
public class Instruccion {
    //Clase etiqueta
    private String textEtiqueta; // Informacion que contendra el objeto
    private Boolean esEtiqueta; // permite determinar un componente de la instruccion

    //Clase Codop
    private String textCodop;// Informacion que contendra el objeto
    private String direct; //Almacena la directiva de un mnemonico
    private String taman; //Almacena el tamaño del comando segun el operando
    private boolean esCodop;// permite determinar un componente de la instruccion
                            // es codOP o no]
    private String tamDir; //Almacena el tamaño de la directiva
    private String tamDirEXT; //Almacena el tamaño de la directiva
    private String EXT;

    //Clase oper
    private String textOper; // Informacion que contendra el objeto
    private Boolean esOperando; // permite determinar un componente de la instruccion
    private String Taman2; //Espacio en bytes del operando
    private String tipoOper; //Tipo de operando
    
    //Seccion postbyte
    private String postByteInst; //Almacena el postbyte de la instruccion
    private String bytesPorCal;//Almacena los Bytes por calcular

    

    private String contLog;//Almacena en valor HEX el contador logico
    private String dir_inic;//Almacena la primera posicion del programa (operando de ORG)
    private String tipoPosM; //Tipo de posicion de memoria, para el desarrollo del archivo lst
    private String ValorEQU;
    
    
    private Boolean Bitscinco;
    
    public Boolean getBitscinco() {
        return Bitscinco;
    }

    public String getTamDirEXT() {
        return tamDirEXT;
    }

    public void setTamDirEXT(String tamDirEXT) {
        this.tamDirEXT = tamDirEXT;
    }
    

    public void setBitscinco(Boolean Bitscinco) {
        this.Bitscinco = Bitscinco;
    }

    public String getValorEQU() {
        return ValorEQU;
    }

    public void setValorEQU(String ValorEQU) {
        this.ValorEQU = ValorEQU;
    }
    
    public String getDir_inic() {
        return dir_inic;
    }

    public void setDir_inic(String dir_inic) {
        this.dir_inic = dir_inic;
    }
    

    public String getTipoPosM() {
        return tipoPosM;
    }

    public void setTipoPosM(String tipoPosM) {
        this.tipoPosM = tipoPosM;
    }

    public String getContLog() {
        return contLog;
    }

    public void setContLog(String contLog) {
        this.contLog = contLog;
    }

    public String getPostByteInst() {
        return postByteInst;
    }
    public void setPostByteInst(String postByteInst) {
        this.postByteInst = postByteInst;
    }

    public String getEXT() {
        return EXT;
    }

    public void setEXT(String EXT) {
        this.EXT = EXT;
    }
    
    //Para almacenar
    private ArrayList<String> etiquetas;
    private ArrayList<String> valoresEtiqueta; //para guardar el valor de la etiqueta
    // Las etiquetas
    /**
     * En este metodo guardamos la etiqueta y el valor de esta 
     * @param etiqueta etiqueta es el nombre de la etiqueta que va entrar y guardar su valor
     * despues guardamos la etiqueta y si esa etique tienen EQU como codop se va guaradar el valor que tiene este, 
     * y si no es el codop EQU entonce guardaremos el valor del contlog
     * Arrylist etiquetas = en esta arrylist se va gurdar el nombre de la etiqueta
     * Arrylist valoresetiquetas = en esta arrylist se va gusdar el valor de la etiqueta 
     * etiqueta [0] el valor de la etiqueta que esta guardada en esa posicion esta gurdad en la misma posicion
     * solo que en el arraylist de valoresetiqueta
     */
    public void agregarEtiqueta(String etiqueta) {

        if (etiquetas == null) {
            etiquetas = new ArrayList<>();
            valoresEtiqueta = new ArrayList<>();
        }
        etiquetas.add(etiqueta);
        // Si es EQU, almacenamos el operando, de lo contrario almacenamos CONTLOG
        if (this.textCodop.equalsIgnoreCase("EQU")) {
            //El .equalsIgnoreCase es para comparar dos cadenas de caracteres, ademas 
            //que ignora las diferencias entre mayúsculas y minúsculas. 
            valoresEtiqueta.add(this.textOper);
        } else {
            valoresEtiqueta.add(this.contLog);
        }
    }
    public void limpiarArrEtiquetas()
    {
        if(valoresEtiqueta.isEmpty() || etiquetas.isEmpty()){}
        else {valoresEtiqueta.clear();etiquetas.clear();}
    }

    public ArrayList<String> getEtiquetas() {
        return etiquetas;
    }

    public ArrayList<String> getValoresEtiqueta() {
        return valoresEtiqueta;
    }

    public String getTextEtiqueta() {
        return textEtiqueta;
    }

    public void setTextEtiqueta(String textEtiqueta) {
        this.textEtiqueta = textEtiqueta;
    }

    public Boolean getEsEtiqueta() {
        return esEtiqueta;
    }

    public void setEsEtiqueta(Boolean esEtiqueta) {
        this.esEtiqueta = esEtiqueta;
    }

    public String getTextCodop() {
        return textCodop;
    }

    public void setTextCodop(String textCodop) {
        this.textCodop = textCodop;
    }

    public String getDirect() {
        return direct;
    }

    public void setDirect(String direct) {
        this.direct = direct;
    }
    
    public String getBytesPorCal() {
        return bytesPorCal;
    }

    public void setBytesPorCal(String bytesPorCal) {
        this.bytesPorCal = bytesPorCal;
    }
    public String getTaman() {
        return taman;
    }

    public void setTaman(String taman) {
        this.taman = taman;
    }

    public boolean getEsCodop() {
        return esCodop;
    }

    public void setEsCodop(boolean esCodop) {
        this.esCodop = esCodop;
    }

    public String getTamDir() {
        return tamDir;
    }

    public void setTamDir(String tamDir) {
        this.tamDir = tamDir;
    }

    public String getTextOper() {
        return textOper;
    }

    public void setTextOper(String textOper) {
        this.textOper = textOper;
    }

    public Boolean getEsOperando() {
        return esOperando;
    }

    public void setEsOperando(Boolean esOperando) {
        this.esOperando = esOperando;
    }

    public String getTaman2() {
        return Taman2;
    }

    public void setTaman2(String Taman2) {
        this.Taman2 = Taman2;
    }

    public String getTipoOper() {
        return tipoOper;
    }

    public void setTipoOper(String tipoOper) {
        this.tipoOper = tipoOper;
    }
    /***************************
    * Parte 3 Desarrollo de CONTLOG
    ****************************/
    /**
     * 
     * @param pesoPr Ingresa pesoPr para que acumule el valor del contador logico
     * @param tamInst Ingrese el tamanyo de la instruccion
     * @param codop Ingresa el codop, Para saber si es ORG o no
     * @return contlog. Regresa el valor del contador
     */
    public String calContLog(long pesoPr)
    {
        String contlog = "-";
        String contHex = Conversor.decAHex(pesoPr);
        contlog = ("$"+contHex);
        return contlog;
    }

    public String retTipoPosM(String codop)
    {
        String tipoPM="";
        if(codop.equalsIgnoreCase("ORG"))
            tipoPM = "DIR_INIC";
        else if(codop.equalsIgnoreCase("EQU"))
            tipoPM = "VALOR";
        else tipoPM = "CONT_LOG";
        return tipoPM;
    }
    
    
    /*****************************
    * Fin de desarrollo de CONTLOG
    ******************************/
    public static String convertirAHexadecimalparalatabla(String valor) {
        int valorDecimal;
    
        // Detectar el tipo de operando basado en el formato
        if (valor.matches("@[0-7]+")) {
            // Si es octal
            valorDecimal = Integer.parseInt(valor.substring(1), 8);
        } else if (valor.matches("%[01]+")) {
            // Si es binario
            valorDecimal = Integer.parseInt(valor.substring(1), 2);
            
        } else if (valor.matches("\\$[0-9A-Fa-f]+")) {
            // Si es hexadecimal
            valorDecimal = Integer.parseInt(valor.substring(1), 16);
        } else if (valor.matches("[0-9]+")) {
            // Si es decimal
            valorDecimal = Integer.parseInt(valor);
        } else {
            System.out.println("Formato de operando no válido.");
            return null;
        }
    
        // Convertir a hexadecimal y agregar ceros a la izquierda
        String valorHexadecimal = "";
        for (int i = 0; i < 4 - Integer.toHexString(valorDecimal).length(); i++) {
            valorHexadecimal += "0";
        }
        valorHexadecimal += Integer.toHexString(valorDecimal).toUpperCase();
    
        return valorHexadecimal;
    }
 
    //metodo para saber si la etiqueta se repite
    public static boolean ContieneRepetidos(ArrayList<String> etiquetas) {
        for (int i = 0; i < etiquetas.size(); i++) {
            for (int j = i + 1; j < etiquetas.size(); j++) {
                if (etiquetas.get(i).equals(etiquetas.get(j))) {
                    return false; // Se encontró un valor repetido
                }
            }
        }
        return true; // No se encontraron valores repetidos
    }
    private int contador = 0;

    public int getContador() {
        return contador;
    }

    public void setContador(int nuevoValor) {
        contador = nuevoValor;
    }

    public int obtenerNumeroIncremental() {
        contador++;
        return contador;
    }
    /**
     * Sirve para determinar si una etiqueta cumple con las condiciones
     * @param etiqueta Ingresa la etiqueta para comprobar
     * @return true or false. true si es una etiqueta
     */
    public boolean comprobarEtiqueta(String etiqueta)
    {
        char aux = etiqueta.charAt(0); // Toma el primer caracter de etiqueta
        int valorASCII = (int) aux; // Para rescatar el equivalente decimal ASCII del primer caracter
        boolean esEtiqueta = false;
        if (valorASCII >= 97 && valorASCII <= 122 || valorASCII >= 65 && valorASCII <= 90) 
        {
            if(etiqueta.length() <= 8)
            {
                if (etiqueta.matches("[a-zA-z0-9]+"))
                {
                    esEtiqueta = true;
                }
            }
        } else {
        System.out.println("Error: Una etiqueta debe iniciar con una letra.");
        esEtiqueta = false;
        }
        return esEtiqueta;
    }
    public String postbyte(String[] cadenas) {
        if (cadenas.length >= 5) {
            setPostByteInst(cadenas[3]);
            return getPostByteInst();
        } else {
            System.err.println("El arreglo de cadenas no tiene suficientes elementos.");
            return null; 
        }
    }
    
    public String bytes(String[] cadenas) {
        if (cadenas.length >= 5) {
            setBytesPorCal(cadenas[4]);
            return getBytesPorCal();
        } else {
            System.err.println("El arreglo de cadenas no tiene suficientes elementos.");
            return null; 
        }
    }
}
   
                                                

