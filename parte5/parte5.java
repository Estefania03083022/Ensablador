package parte5;
import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;

import javax.swing.JOptionPane;


public class parte5 
{
    
    static Tabla tb = new Tabla(); //Para imprimir la tabla
    static S19Tabla s19tab = new S19Tabla();
    static Instruccion Inst = new Instruccion(); //Objeto para el manejo de las instrucciones o lineas del asm
    static s19 S19 = new s19();
    static ArrayList<String> lineas = new ArrayList<String>();
    static ArrayList<String> segLec = new ArrayList<String>();
    static String directivasORGyEND[] = new String[] {"-","-","-"}; //Para almacenar las directivas ORG y END
    static int pesoPr = -1; //Almacena el peso de programa en decimal
    public static void main(String[] args)
    {
        cdPt4();
    }
    //poner extraer lineas
    public static boolean extraerLineas(String nombreArchivo, String codop, ArrayList<String> cadenas)
    {
        int i = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) 
        {
            String linea;
            while((linea = br.readLine()) != null)
            {
                if(linea.startsWith(codop))
                {
                    cadenas.add(i,linea);
                    i++;
                }
            }
        }catch(IOException e) {System.err.println("Error al leer el archivo: ");}
        if(cadenas.isEmpty()) return false; else return true;
    }
    public static void escribirEnLST(File LST) {
        if (Inst.getTextEtiqueta().equals("-")) Inst.setTextEtiqueta("NULL");
        if (Inst.getTextCodop().equals("-")) Inst.setTextCodop("NULL");
        if (Inst.getTextOper().equals("-")) Inst.setTextOper("NULL");
    
        String codop = Inst.getTextCodop();
        String contenido = "";
    
        if (codop.equals("ORG")) {
            contenido = Instruccion.convertirAHexadecimalparalatabla(Inst.getTextOper());
        } else if (codop.equals("EQU")) {
            contenido = Instruccion.convertirAHexadecimalparalatabla(Inst.getValorEQU());
        } else {
            contenido = Instruccion.convertirAHexadecimalparalatabla(Inst.getContLog());
        }
    
        try (RandomAccessFile rndA = new RandomAccessFile(LST.getName(), "rw");) {
            rndA.seek(rndA.length());
            rndA.writeBytes(Inst.getTipoPosM() + "\t"); // Tipo de posicion 
            rndA.writeBytes(contenido + "\t"); // Aquí se cambió la línea para usar el contenido adecuado
            rndA.writeBytes(Inst.getTextEtiqueta() + "\t");
            rndA.writeBytes(codop + "\t");
            rndA.writeBytes(Inst.getTextOper() + "\n");
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: ");
        }
    }
    public static void escribirEnTXT(ArrayList<String> linea)
    {
        String codop = Inst.getTextCodop();
        String contenido = "";
    
        if (codop.equals("ORG")) {
            contenido = Instruccion.convertirAHexadecimalparalatabla(Inst.getTextOper());
        } else if (codop.equals("EQU")) {
            contenido = Instruccion.convertirAHexadecimalparalatabla(Inst.getValorEQU());
        } else {
            contenido = Instruccion.convertirAHexadecimalparalatabla(Inst.getContLog());
        }
        
        linea.add(Inst.getTipoPosM()+";"+contenido+";"+Inst.getTextEtiqueta()+";"+codop+";"
                +Inst.getTextOper()+";"+Inst.getDirect()+";"+Inst.getTamDir()+";"
                +Inst.getTaman()+";"+Inst.getBytesPorCal()+";"+Inst.getPostByteInst());
    }

    //Para la tabla Tabsim
    public static void crearTablaSim(File archivoTabsim) {
        // Verificar si el archivo existe y eliminarlo si es necesario
        if (archivoTabsim.exists()) {
            if (archivoTabsim.delete()) {//para eliminar
                
                System.out.println("Se eliminó el archivo existente: " + archivoTabsim.getName());
            } else {
                System.err.println("No se pudo eliminar el archivo existente: " + archivoTabsim.getName());
                return;  // porsi no se elimina
            }
        }else{

        try {
            // Crear el archivo
            if (archivoTabsim.createNewFile()) {
                System.out.println("Se creó el archivo: " + archivoTabsim.getName());
            } else {
                System.err.println("No se pudo crear el archivo: " + archivoTabsim.getName());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    }
    public static void crearLST(File archivoLST)
    {
        /*****************************
        * Creacion archivo lst
        ******************************/
        if(archivoLST.exists() == true){//Si el archivo existe entonces para eliminarlo
            if (archivoLST.delete()) {//para eliminar
                System.out.println("Se eliminó el archivo existente: " + archivoLST.toString());
            } else {
                System.err.println("No se pudo eliminar el archivo existente: " + archivoLST.toString());
                return;  // porsi no se elimina
            }
        }else{
        try
        {
            archivoLST.createNewFile();
            System.out.println("Se creo el archivo: "+archivoLST.getName()); 
        }catch(IOException e) {e.printStackTrace();}   
        try(RandomAccessFile rndA =new RandomAccessFile(archivoLST.getName(),"rw");)
        {rndA.writeBytes("TIPO\t\tVALOR\tETQ\tCODOP\tOPER\n");}catch(IOException e) {e.printStackTrace();}   
        }//fin del else 
        
        /*****************************
        * Fin de creacion archivo lst
        ******************************/
    }
    

    public static void escribirEnTablaSim(File archivoTabsim, String tipo, String si, String ti) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoTabsim, true))) {

            writer.write(tipo + "\t\t" + si + "\t" + ti + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void crearS1(File archivoTabsim) {
        // Verificar si el archivo existe y eliminarlo si es necesario
        if (archivoTabsim.exists()) {
            if (archivoTabsim.delete()) {//para eliminar
                
                System.out.println("Se eliminó el archivo existente: " + archivoTabsim.getName());
            } else {
                System.err.println("No se pudo eliminar el archivo existente: " + archivoTabsim.getName());
                return;  // porsi no se elimina
            }
        }else{

        try {
            // Crear el archivo
            if (archivoTabsim.createNewFile()) {
                System.out.println("Se creó el archivo: " + archivoTabsim.getName());
            } else {
                System.err.println("No se pudo crear el archivo: " + archivoTabsim.getName());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    }
    public static void escrivirs19 (File archivoTabsim, String s) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoTabsim, true))) {

            writer.write(s+ System.lineSeparator());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void cdPt4()
    {
        //Creacion de TABSIM
        File archivoTabsim = new File("tabsim.txt");
        File crearS = new File("S19.OBJ");
        crearS1(crearS);
        crearTablaSim(archivoTabsim);
        escribirEnTablaSim(archivoTabsim, "TIPO", "    SI", "     TI");
        //Escoger archivo
        String nombreArchivo = Tabla.chooseFile();
        System.out.println(nombreArchivo);
        //Creacion de archivo LST
        String [] nombreLST = nombreArchivo.split("\\."); //Separa el nombre del archivo por el punto
        System.out.println(nombreLST[0]);
        System.out.print(nombreLST[1]);
        File archivoLST = new File(nombreLST[0]+".lst");//Servira para crear el archivo 
        File archivoS19 = new File(nombreLST[0]+".S19");//Servira para crear el archivo 
        System.out.println("Nombre del archivo LST: " + archivoLST.toString());
        crearLST(archivoLST);
        S19.crearS19(archivoS19);
        //Reiniciar variables y objetos
        boolean bandera = true;//Esta variable es para iniciar el bucle de inicio del programa
        pesoPr = -1;
        lineas.clear();
        segLec.clear();
        Inst.setTextEtiqueta("-");
        Inst.setTamDir("");
        Inst.setTextCodop("-");
        Inst.setDirect("-");
        Inst.setTextOper("-");
        Inst.setPostByteInst("-");
        Inst.setTamDir("-");
        S19.setPostbyte("");
        S19.setS0("");
        S19.setS1("");
        S19.setS5("");
        S19.setS9("");
        S19.setCc("");
        S19.setCk("");
        S19.setData("");
        S19.setAddr("");
        directivasORGyEND[0] = "-";
        directivasORGyEND[1] = "-";
        directivasORGyEND[2] = "-";
        Inst.setBitscinco(false);
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) 
        {
            String linea;
            Inst.setTaman("-");
            while ((linea = br.readLine()) != null) 
            { // Sirve para recorrer todas las lineas de texto
              // Set inicial de objetos
                Inst.setTextEtiqueta("-");
                Inst.setTextCodop("-");
                Inst.setTextOper("-");
                Inst.setEsEtiqueta(false);
                Inst.setEsCodop(false);
                boolean esComentario = true;
                bandera = true;
                while (bandera) 
                {      
                    if(pesoPr != -1) 
                    {   
                        if(Inst.getTaman().equals("-")) pesoPr = pesoPr;
                        else pesoPr += Integer.parseInt(Inst.getTaman()); 
                        Inst.setContLog(Inst.calContLog(pesoPr));
                    }
                    // Verificar si la línea es un comentario
                    if (nombreArchivo == null) {
                        System.out.println("No hay contenido en el archivo");
                    } else {
                        // Analizar la línea
                        String[] palabras = linea.split("\\s+"); // Dividir la línea por espacios en blanco
                        if (linea.trim().startsWith(";")) 
                        { // Se utiliza para validar si detecta en la palabra un ;
                          // entonces sera comentario
                          if(linea.trim().length()<=80)
                          {
                            esComentario = true; // Valida que si encontro cometario
                            if (esComentario) {
                                bandera = false;
                            }
                          }else{ System.out.println("ERROR: Comentario sobrepasa los 80 caracteres");esComentario = false; bandera = false;}
                            
                        } else { // para validar si es etiqueta
                            for (String palabra : palabras) { // Recorre la palabra
                                if (palabra.endsWith(":")) // && palabra.matches("[A-Za-z]+") &&
                                                           // palabra.matches("[0-9]+"))
                                // && palabra != "")
                                { // verifica si la palabra tiene dos puntos entonces es etiqueta
                                  // etiqueta = palabra.substring(0, palabra.length() - 1);//Para recorrer toda la
                                  // palabra
                                  // System.out.println("entra condicional");
                                    Inst.setTextEtiqueta(palabra.substring(0, palabra.length()));
                                    Inst.setEsEtiqueta(true);
                                    char aux = Inst.getTextEtiqueta().charAt(0); // Toma el primer caracter de etiqueta
                                    int valorASCII = (int) aux; // Para rescatar el equivalente decimal ASCII del primer
                                                                // caracter
                                    if (valorASCII >= 97 && valorASCII <= 122 || valorASCII >= 65 && valorASCII <= 90) {
                                    } else {
                                        System.out.println("Error: Una etiqueta debe iniciar con una letra.");
                                        Inst.setTextEtiqueta("Error"); // Reiniciar etiqueta
                                        Inst.setEsEtiqueta(false);
                                    }
                                    if (Inst.getTextEtiqueta().length() > 8) {
                                        System.out
                                                .println("Error: Etiqueta excede la longitud maxima de 8 caracteres.");
                                        Inst.setTextEtiqueta("Error"); // Reiniciar etiqueta
                                        Inst.setEsEtiqueta(false);
                                    }
                                }else if(palabra.matches("")){
                                    Inst.setEsEtiqueta(false);
                                } 
                                else if (palabra.matches("[A-Za-z.]+") && Inst.getEsCodop()== false) {// Validacion del codop
                                    // codop = palabra;
                                    Inst.setTextCodop(palabra);
                                    Inst.setEsCodop(true);
                                    if (!Inst.getTextCodop().matches("[A-Za-z.]+")) {
                                        System.out.println(
                                                "Error: Codop debe estar compuesto unicamente por letras o un punto.");
                                        Inst.setTextCodop("Error");
                                        // Reiniciar codop
                                        Inst.setEsCodop(false);
                                    }
                                    if (Inst.getTextCodop().length() > 5) {
                                        System.out.println("Error: Codop excede la longitud maxima de 5 caracteres.");
                                        Inst.setTextCodop("Error");
                                        // Reiniciar codop
                                        Inst.setEsCodop(false);
                                    }
                                    if(Inst.getTextCodop().equalsIgnoreCase("EQU") && Inst.getEsEtiqueta()== false){
                                        Inst.setTextCodop("Error");
                                        // Reiniciar codop
                                        Inst.setEsCodop(false);
                                    }else{
                                        Inst.setTextCodop(palabra);
                                        Inst.setEsCodop(true);
                                    }
                                } else if (!palabra.startsWith("  ")) 
                                { // Se utiliza para validar si es un operando. operando = palabra;
                                        Inst.setTextOper(palabra);
                                        Inst.setEsOperando(true);
                                }else{Inst.setTextOper("-");Inst.setEsOperando(false);}
                            }
                            if (Inst.getEsEtiqueta() == false && Inst.getEsCodop() == false || esComentario == false) 
                            {
                                bandera = false;
                                System.out.println("ERROR");
                                System.out.println("\n________________________________\n");
                            } else 
                            {
                                System.out.println(pesoPr);

                            if(Inst.getEsEtiqueta()== true){

                            }
                                
                                /*****************************
                                * DIRECT
                                ******************************/
                                if(Inst.getTextOper().equals("-") ){
                                    Inst.setEsOperando(false);
                                }
                                if(Inst.getEsOperando() == false || Inst.getEsOperando()==false && Inst.getEsEtiqueta()== false)
                                {
                                    if(Inst.getTextCodop().equals("END")){Inst.setDirect("DIRECT");}
                                    else{
                                    Inst.setDirect("INH");
                                    Inst.setTamDir("");
                                    }
                                }
                                /*****************************
                                * IMM
                                ******************************/
                                else if(Inst.getTextOper().startsWith("#")) //Se trata de una directiva inmediata
                                {
                                    long conv = 0;
                                    if(Inst.getTextOper().startsWith("#$"))
                                    {
                                        if (Inst.getTextOper().matches("[0-9A-Fa-f]+")) 
                                        {
                                            String hex = Inst.getTextOper().substring(2, Inst.getTextOper().length());
                                            conv = Conversor.hexADec(hex);
                                        }
                                    }else if(Inst.getTextOper().startsWith("#%"))
                                    {
                                        if (Inst.getTextOper().matches("[0-1]+")) 
                                        {
                                            String bin = Inst.getTextOper().substring(2, Inst.getTextOper().length());
                                            conv = Long.parseLong(bin, 2);
                                        }
                                    }else if(Inst.getTextOper().startsWith("#@"))
                                    {
                                        if (Inst.getTextOper().matches("[0-7]+")) 
                                        {
                                            String oct = Inst.getTextOper().substring(2, Inst.getTextOper().length());
                                            conv = Conversor.octADec(Long.parseLong(oct));
                                        }
                                    }
                                    else if(Inst.getTextOper().startsWith("#"))
                                    {
                                        if (Inst.getTextOper().matches("#[A-Za-z0-9]+"))
                                        {
                                            Inst.setDirect("IMM");
                                            Inst.setTipoOper("Etiqueta");
                                        }
                                        else 
                                        {
                                            conv = Long.parseLong(Inst.getTextOper().substring(1, Inst.getTextOper().length()));
                                        }
                                    }
                                        if(conv >= 0 && conv <= 255)
                                        {
                                            Inst.setDirect("IMM");
                                            Inst.setTipoOper("opr8i");
                                        }else if(conv >= 0 && conv <= 65535 && !Inst.getTextCodop().endsWith("A") && !Inst.getTextCodop().endsWith("B") && !Inst.getTextCodop().endsWith("C")
                                                && !Inst.getTextCodop().endsWith("a") && !Inst.getTextCodop().endsWith("b") && !Inst.getTextCodop().endsWith("c"))
                                        {
                                            Inst.setDirect("IMM");
                                            Inst.setTipoOper("opr16i");
                                        }else if(Inst.getTipoOper().equals("Etiqueta")) //Comprueba que tenga formato de etiqueta
                                        {
                                            Inst.setDirect("IMM");
                                        }
                                        else
                                        {
                                            System.out.println("ERROR: Operando fuera de rango");
                                            Inst.setDirect("Error");
                                            Inst.setTamDir("");
                                        }
                                }
                                else if(EncontrarCaracter.encontarComa(Inst.getTextOper()))
                                {
                                    long conv=0;
                                    String partes[] = Inst.getTextOper().split(",");
                                    String ladoIzq = partes[0].substring(0, partes[0].length());
                                    String ladoDer = partes[1].substring(0, partes[1].length());
                                    if(ladoIzq.matches("A|a|B|b|D|d|X|x|Y|y|SP|sP|Sp") && ladoDer.startsWith("$")
                                            || ladoDer.length() >= 3 && ladoDer.matches("[A-Z|a-z|0-9]+"))
                                    {//REL    
                                            if(ladoDer.startsWith("$"))
                                            {
                                                    Inst.setDirect("REL(9-bit)");
                                                    Inst.setTamDir("");
                                                    Inst.setTipoOper("rel9");
                                            }
                                            else if(ladoDer.length() >= 3 && ladoDer.matches("[A-Z|a-z|0-9]+"))
                                                {
                                                    Inst.setDirect("REL(9-bit)");
                                                    Inst.setTamDir("");
                                                    Inst.setTipoOper("rel9");  
                                                }else{
                                                Inst.setDirect("Error: operando incorrecto");
                                                Inst.setTamDir("");
                                            }
                                    }  
                                    /**
                                     * Segmento de codigo para determinar si es una directiva indirecta
                                     */  
                                    else if(ladoIzq.startsWith("["))
                                    {
                                        if (ladoDer.endsWith("]")) 
                                        {   
                                            ladoIzq = ladoIzq.substring(1);
                                            ladoDer = ladoDer.substring(0,ladoDer.length()-1);
                                            if(ladoIzq.matches("[0-9]+")) //Es un numero
                                            {
                                                if(ladoDer.matches("X|Y|x|y|SP|sp|pc|PC|sP|Sp|pC|Pc"))
                                                { 

                                                    conv = Long.parseLong(ladoIzq.substring(0, ladoIzq.length()));
                                                    if(conv >= 0 && conv <= 65535)
                                                    {
                                                        Inst.setDirect("[IDX2]");
                                                        Inst.setTamDir("(16bits)");
                                                        Inst.setTipoOper("[oprx16,xysp]");
                                                    }else
                                                    {
                                                        System.out.println("ERROR: Operando fuera de rango");
                                                        Inst.setDirect("Error");
                                                        Inst.setTamDir("-");
                                                    }
                                                }else
                                                {
                                                    System.out.println("ERROR: Operando no valido. Debe ser X,Y,SP,PC");
                                                    Inst.setDirect("Error");
                                                    Inst.setTamDir("-");
                                                }
                                            /**
                                            * Segmento de codigo para determinar si es una directiva [D,IDX]
                                            */
                                            }else if(ladoIzq.matches("D|d"))
                                            {
                                               if(ladoDer.matches("X|Y|x|y|SP|sp|pc|PC|sP|Sp|pC|Pc"))
                                               {
                                                    Inst.setDirect("[D,IDX]");
                                                    Inst.setTamDir("-");
                                                    Inst.setTipoOper("[D,xysp]");
                                               }else
                                               {
                                                    System.out.println("ERROR: Operando no valido. Debe ser X,Y,SP,PC");
                                                    Inst.setDirect("Error");
                                                    Inst.setTamDir("-");
                                               } 
                                            }else{
                                                System.out.println("ERROR: Operando no valido. Debe ser D o un numero");
                                                Inst.setDirect("Error");
                                                Inst.setTamDir("-");}
                                         }else
                                            {
                                                System.out.println("ERROR: Operando no valido. Falta cerrar corchete");
                                                Inst.setDirect("Error");
                                                Inst.setTamDir("-");
                                            }
                                    /**
                                     * Segmento de codigo, no tiene corchetes IDX, IDX1, IDX2, pre/post/ acum
                                     */
                                    //** Es un numero **//
                                    }else if(ladoIzq.matches("[0-9]+") || ladoIzq.matches("-[0-9]+")
                                    || ladoIzq.equals(" ") || ladoIzq =="")
                                    {    
                                        if(ladoIzq.equals(" ") || ladoIzq == ""){conv = 0;}
                                        else{conv = Long.parseLong(ladoIzq);}
                                        if(ladoDer.startsWith("+") || ladoDer.startsWith("-"))
                                        {
                                            if(ladoDer.substring(1).matches("X|x|Y|y|SP|sp|Sp|sP"))
                                            {
                                                if(conv >= 1 && conv <= 8)
                                                {
                                                    Inst.setDirect("IDX");
                                                    Inst.setTamDir("(pre)");
                                                    Inst.setTipoOper("oprx0_xysp");
                                                }else
                                                {
                                                    System.out.println("ERROR: Operando fuera de rango");
                                                    Inst.setDirect("Error");
                                                    Inst.setTamDir("-");
                                                }
                                            }else{Inst.setDirect("Error: Registro ingresado incorrecto");}  
                                        }else if(ladoDer.endsWith("+") || ladoDer.endsWith("-"))
                                        {
                                            if(ladoDer.substring(0, ladoDer.length()-1).matches("X|x|Y|y|SP|sp|Sp|sP"))
                                            {
                                                if(conv >= 1 && conv <= 8)
                                                {
                                                    Inst.setDirect("IDX");
                                                    Inst.setTamDir("(post)");
                                                    Inst.setTipoOper("oprx0_xysp");
                                                }else
                                                {
                                                    System.out.println("ERROR: Operando fuera de rango");
                                                    Inst.setDirect("Error");
                                                    Inst.setTamDir("-");
                                                }
                                            }else{Inst.setDirect("Error: Registro ingresado incorrecto");}
                                        }else if(ladoDer.matches("X|x|Y|y|SP|sp|PC|pc|sP|Sp|pC|Pc"))
                                        {
                                            if( conv >= -16 && conv <= 15)
                                            {
                                                Inst.setBitscinco(true);
                                                Inst.setDirect("IDX");
                                                Inst.setTamDir("(5bits)");
                                                Inst.setTipoOper("oprx5");
                                                
                                            }else if(conv >= -256 && conv <= -17 || conv >= 16 && conv <= 255)
                                            {
                                                Inst.setDirect("IDX1");
                                                Inst.setTamDir("(9bits)");
                                                Inst.setTipoOper("oprx9");
                                            }else if(conv >= 256 && conv <= 65535)
                                            {
                                                Inst.setDirect("IDX2");
                                                Inst.setTamDir("(16bits)");
                                                Inst.setTipoOper("oprx16");
                                            }else{
                                                System.out.println("ERROR: Operando fuera de rango");
                                                Inst.setDirect("Error");
                                                Inst.setTamDir("-");
                                            }    
                                        }else
                                            {
                                                System.out.println("ERROR: Operando no valido. Debe ser X,Y,SP,PC");
                                                Inst.setDirect("Error");
                                                Inst.setTamDir("-");
                                            }
                                    //** No es un numero **// ** Acumulador ** //
                                    }else if(ladoIzq.matches("A|a|B|b|D|d"))
                                    {
                                        if(ladoDer.matches("X|x|Y|y|SP|sp|PC|pc|sP|Sp|pC|Pc"))
                                        {
                                            Inst.setDirect("IDX");
                                            Inst.setTamDir("(acumulador)");
                                        }else
                                            {
                                                System.out.println("ERROR: Operando no valido. Debe ser X,Y,SP,PC");
                                                Inst.setDirect("Error");
                                                Inst.setTamDir("-");
                                            }   
                                    }else
                                    {
                                        System.out.println("ERROR: Operando no valido. Debe ser un registro a|b|d o un numero");
                                        Inst.setDirect("Error");
                                        Inst.setTamDir("");
                                    }
                                }                             
                            //    }                             
                                else //Si en el operando no hay una coma
                                {
                                    /**
                                     * Segmento de codigo para conocer si el operando es para un directo/extendido
                                     */
                                    if(Inst.getTextOper().matches("[$|%|@|0-9|A-F|a-f]+")) //Es un numero
                                    {
                                        long conv = 0;
                                        conv = Conversor.convADec(Inst.getTextOper());
                                        
                                        if(conv >= 0 && conv < 256)
                                        {

                                            Inst.setDirect("DIR");
                                            Inst.setTamDir("(8bits)");
                                            Inst.setTipoOper("opr8a");
                                        }else if(conv >255 && conv <= 65535) 
                                       {
                                            Inst.setDirect("EXT");
                                            //Inst.setTamDir("(16bits)");
                                            Inst.setTipoOper("opr16a");
                                            
                                        }
                                    }
                                    else if(Inst.getTextOper().matches("[A-Za-z0-9_]+"))
                                    { //Nombre de una etiqueta
                                        if(Inst.getTextOper().length() <= 5 )
                                        {
                                                Inst.setDirect("REL");
                                                if(Inst.getTextCodop().startsWith("B") ||
                                                        Inst.getTextCodop().startsWith("b"))
                                                {Inst.setTamDir("(8bits)");}
                                                else if(Inst.getTextCodop().startsWith("L") || 
                                                        Inst.getTextCodop().startsWith("l"))
                                                {Inst.setTamDir("(16bits)");}
                                        }                                    
                                    }else
                                    {
                                        System.out.println("ERROR: Operando fuera de rango");
                                        Inst.setDirect("Error");
                                        Inst.setTamDir("");
                                    }
                                    if(Inst.getTextCodop().matches("ORG|org") || Inst.getTextCodop().matches("END|end")
                                        ||Inst.getTextEtiqueta().matches("EQU|equ")){
                                    Inst.setDirect("DIRECT");
                                    Inst.setTamDir("");
                                    Inst.setTaman("-");
                                }if(Inst.getTextCodop().equalsIgnoreCase("EQU")){
                                    Inst.setDirect("DIRECT");
                                    Inst.setTamDir("");
                                    Inst.setTaman("-");
                                    Inst.setValorEQU(Inst.getTextOper());
                                }
                            }
                                if(extraerLineas("Salvation.txt",Inst.getTextCodop(),lineas))
                                {
                                    /*
                                     * cadenas[0] corresponde al nombre del codop (Ejemplo: ADDA)
                                     * cadenas[1] corresponde al tipo de operando (Ejemplo: opr8a)
                                     * cadenas[2] corresponde al modo de direccionamiento (Ejemplo: DIR)
                                     * cadenas[3] corresponde al postbyte por calcular
                                     * cadenas[4] corresponde a los bytes por calcular
                                     * cadenas[5] corresponde al tamaño de la instruccion (Ejemplo: 3)
                                     */
                                    boolean cambioRELADIR = false;
                                    for (int i = 0; i < lineas.size(); i++)
                                    {
                                        String[] cadenas = lineas.get(i).split(";");
                                        if (Inst.getTextCodop().equals(cadenas[0]) && Inst.getDirect().equals(cadenas[2])) 
                                        {
                                            Inst.setTipoOper(cadenas[1]);//Inserta el tipo de operando
                                            Inst.setPostByteInst(cadenas[3]); //Inserta el postbyte por calcular
                                            Inst.setBytesPorCal(cadenas[4]); //Inserta los bytes por calcular
                                            Inst.setTaman(cadenas[5]); //Inserta el tamaño o bytes totales de la instruccion
                                        }else if(Inst.getTextCodop().equals(cadenas[0]) && Inst.getDirect().equals("DIR") && cadenas[2].equals("REL")|| 
                                                Inst.getDirect().equals("EXT") && cadenas[2].equals("REL") )
                                        {
                                            if(Inst.getDirect().equals("EXT") && cadenas[1].equals("rel8"))
                                                Inst.setDirect("ERROR: fuera de rango");
                                            else if(Inst.getDirect().equals("DIR") && cadenas[1].equals("rel16"))
                                                Inst.setDirect("ERROR: el operando deben corresponder a 16bit");
                                            else
                                            {
                                                Inst.setTipoOper(cadenas[1]); // Insertar el tipo de operando
                                                Inst.setDirect(cadenas[2]);   //Inserta el modo de direccionamiento  
                                                Inst.setPostByteInst(cadenas[3]); //Inserta el postbyte por calcular
                                                Inst.setBytesPorCal(cadenas[4]); //Inserta los bytes por calcular
                                                Inst.setTaman(cadenas[5]);  //Inserta el tamaño de la instruccion
                                            }
                                            
                                        }else if(Inst.getTextCodop().equals(cadenas[0]) && Inst.getDirect().equals("REL") 
                                                && (cadenas[2].equals("DIR") || cadenas[2].equals("EXT"))){
                                            Inst.setTipoOper(cadenas[1]); // Insertar el tipo de operando
                                            Inst.setDirect(cadenas[2]);   //Inserta el modo de direccionamiento  
                                            Inst.setPostByteInst(cadenas[3]); //Inserta el postbyte por calcular
                                            Inst.setBytesPorCal(cadenas[4]); //Inserta los bytes por calcular
                                            Inst.setTaman(cadenas[5]);  //Inserta el tamaño de la instruccion
                                            cambioRELADIR = true; 
                                        }
                                        if (Inst.getTextCodop().equals(cadenas[0]) && cadenas[2].equals("EXT") && cambioRELADIR == true)
                                            {
                                                Inst.setEXT(cadenas[3]);
                                                Inst.setTaman(cadenas[5]);
                                                System.out.println("EXT: " + Inst.getEXT());
                                            }
                                    }
                                    /**********************
                                    ******* PARTE 3 ******
                                    **********************/
                                    
                                     /**************************
                                     * Parte 3 ORG/END y Contlog
                                     ***************************/
                                    if (Inst.getTextCodop().toUpperCase().contains("ORG")) {
                                        if (directivasORGyEND[0].equals("-") && Inst.getTextEtiqueta().equals("-")) {
                                            // Aún no se ha almacenado una directiva ORG en el programa
                                            directivasORGyEND[0] = Inst.getTextCodop().toUpperCase();
                                            directivasORGyEND[1] = Inst.getTextOper().substring(1); // Para eliminar el $ del operando
                                            pesoPr = Conversor.hexADec(directivasORGyEND[1]); // Almacena el valor en decimal del operando hexadecimal
                                            //Se le resta uno, para que empiece a contar desde la siguiente posicion
                                            //Conversion de cualquier sistema numerico a hexadecimal
                                            Long convDec = Conversor.convADec(Inst.getTextOper());
                                            String convHex = Long.toHexString(convDec);
                                            if (convHex.length() < 4)
                                            {
                                                while(convHex.length() < 4) convHex = "0"+convHex;
                                            }
                                            //Asigna la posicion inicial en hexadecimal
                                            Inst.setDir_inic(convHex); //Agrega el valor hex del operando de org sin el signo $
                                            System.out.println("####################################");
                                            Inst.setDir_inic(Inst.getDir_inic().substring(0,2) + " " + Inst.getDir_inic().substring(2));
                                            System.out.println("ORG definido: " + "#"+Inst.getDir_inic()+"#");
                                            System.out.println("####################################");
                                        } else {
                                            // Ya se ha definido una directiva ORG o END previamente, muestra un error
                                            System.err.println("Error: Ya se ha definido una directiva ORG o END previamente.");
                                        }
                                    } 
                                    if (Inst.getTextCodop().toUpperCase().contains("END")) {
                                        // Se encontró la directiva END, imprime el último valor sumado
                                        System.out.println("$" + Integer.toHexString(pesoPr).toUpperCase());
                                        
                                    } 
                                    /**************************
                                     * Fin de ORG/END y Contlog
                                     ***************************/
                                    /*****************
                                     * Parte 3 DC y DS
                                     ******************/
                                    if(Inst.getTextCodop().toUpperCase().startsWith("DC"))
                                    {
                                        Inst.setPostByteInst("");
                                        int tam = 0;
                                        String cadVal = Inst.getTextOper().substring(1, Inst.getTextOper().length() - 1);
                                        if(Inst.getTextCodop().toUpperCase().endsWith(".B"))
                                        {
                                            Inst.setDirect("DIRECT");
                                            Inst.setTamDir("(8bits)");
                                            /**
                                             * Segmento de codigo para determinar si es un numero
                                             */
                                            
                                                if(EncontrarCaracter.encontarComa(Inst.getTextOper()))
                                                {
                                                    Inst.setPostByteInst("");
                                                    String partes[] = Inst.getTextOper().split(",");
                                                    for(int i = 0; i < partes.length;i++)
                                                    {
                                                        long conv = Conversor.convADec(partes[i]);
                                                        if(conv >= 0 && conv < 256)
                                                        {
                                                            String postbyte = Conversor.decAHex(conv);
                                                            if(postbyte.length() < 2) postbyte = "0" + postbyte;
                                                            Inst.setPostByteInst(Inst.getPostByteInst() + " " + postbyte + " ");
                                                            tam++;
                                                        }else
                                                        {
                                                            System.out.println("ERROR: el tamano de los operandos no deben superar los 8bits");
                                                            Inst.setPostByteInst(Inst.getPostByteInst() + " " + "error");
                                                            tam = 0;
                                                            i = partes.length;
                                                        }
                                                    }
                                                }else
                                                {
                                                    if(Conversor.esUnNumero(Inst.getTextOper()))
                                                    {
                                                        Inst.setPostByteInst("");
                                                        long conv = Conversor.convADec(Inst.getTextOper());
                                                        if(conv >= 0 && conv < 256)
                                                        {
                                                            String postbyte = Conversor.decAHex(conv);
                                                            if(postbyte.length() < 2) postbyte = "0" + postbyte;
                                                            Inst.setPostByteInst(postbyte + " ");
                                                            tam = 1;
                                                        }else
                                                        {
                                                            System.out.println("ERROR: el tamano de los operandos no deben superar los 8bits");
                                                            Inst.setPostByteInst("Error");
                                                            tam = 0;
                                                        }
                                                    }else if(EncontrarCaracter.sonCar(cadVal))
                                                        {
                                                            //Elimina las comillas
                                                            
                                                            String valHex = "";
                                                            for (int j = 0; j < cadVal.length(); j++)
                                                            {
                                                                valHex += EncontrarCaracter.retornarASCII(cadVal.charAt(j));
                                                            }
                                                            System.out.println("ValHex DC.B: " + "'"+valHex+"'");
                                                            tam = cadVal.length();
                                                            Inst.setPostByteInst(valHex);
                                                        }
                                                }
                                            
                                        }else if(Inst.getTextCodop().toUpperCase().endsWith(".W"))
                                        {
                                           Inst.setDirect("DIRECT");
                                            Inst.setTamDir("(16bits)");

                                                if(EncontrarCaracter.encontarComa(Inst.getTextOper()))
                                                {
                                                    Inst.setPostByteInst("");
                                                    String partes[] = Inst.getTextOper().split(",");
                                                    for(int i = 0; i < partes.length;i++)
                                                    {                                                
                                                        long conv = Conversor.convADec(partes[i]);
                                                        if(conv >= 0 && conv < 65536)
                                                        {
                                                            String postbyte = Conversor.decAHex(conv);
                                                            if(postbyte.length() < 4) 
                                                            {
                                                                while(postbyte.length() < 4)
                                                                {
                                                                    postbyte = "0" + postbyte;
                                                                }
                                                            }
                                                            postbyte = postbyte.substring(0,2) + " " + postbyte.substring(2);
                                                            Inst.setPostByteInst(Inst.getPostByteInst() + " " + postbyte + " ");
                                                            tam++;
                                                        }else
                                                        {
                                                            System.out.println("ERROR: el tamano de los operandos no deben superar los 8bits");
                                                            Inst.setPostByteInst(Inst.getPostByteInst() + " " + "error");
                                                            tam = 0;
                                                            i = partes.length;
                                                        }
                                                    }
                                                    tam = tam * 2;
                                                }else
                                                {
                                                    if(Conversor.esUnNumero(Inst.getTextOper()))
                                                    {
                                                        long conv = Conversor.convADec(Inst.getTextOper());
                                                        if(conv >= 0 && conv < 65536)
                                                        {
                                                            String postbyte = Conversor.decAHex(conv);
                                                            if(postbyte.length() < 4) 
                                                            {
                                                                while(postbyte.length() < 4)
                                                                {
                                                                    postbyte = "0" + postbyte;
                                                                }
                                                            }
                                                            postbyte = postbyte.substring(0,2) + " " + postbyte.substring(2);
                                                            Inst.setPostByteInst(postbyte + " ");
                                                            tam = 2;
                                                        }else
                                                        {
                                                            System.out.println("ERROR: el tamano de los operandos no deben superar los 8bits");
                                                            Inst.setPostByteInst(Inst.getPostByteInst() + " " + "error");
                                                            tam = 0;
                                                        }
                                                    }else if(EncontrarCaracter.sonCar(cadVal))
                                                        {
                                                            //Elimina las comillas
                                                            String valHex = "";
                                                            for (int j = 0; j < cadVal.length(); j++)
                                                            {
                                                                String auxASCII;
                                                                auxASCII = EncontrarCaracter.retornarASCII(cadVal.charAt(j));
                                                                valHex += "00 " + auxASCII;
                                                            }
                                                            
                                                            System.out.println("ValHex DC.B: " + "'"+valHex+"'");
                                                            tam = cadVal.length() * 2;
                                                            Inst.setPostByteInst(valHex);
                                                        }
                                                }
                                        }
                                        Inst.setTaman(String.valueOf(tam));
                                        System.out.println("Tamanyo de la instruccion: "+Inst.getTaman());
                                    }else if(Inst.getTextCodop().toUpperCase().startsWith("DS"))
                                    {
                                        Inst.setPostByteInst("");
                                        int tam = 0;
                                        if(Inst.getTextCodop().toUpperCase().endsWith(".B"))
                                        {
                                            Inst.setDirect("DIRECT");
                                            Inst.setTamDir("(8bits)");
                                            if(Inst.getTextOper().matches("[0-9]+"))//Debe ser decimal
                                            {
                                             tam = Integer.parseInt(Inst.getTextOper());
                                             Inst.setTaman(Inst.getTextOper());
                                             Inst.setPostByteInst("");
                                             String postByte = "";
                                             for(int i = 0; i < tam; i++)
                                             {
                                                 postByte += "00 ";
                                                 Inst.setPostByteInst(postByte);
                                             }
                                             System.out.println("DS.B: " + postByte);
                                            }
                                        }else if(Inst.getTextCodop().toUpperCase().endsWith(".W"))
                                        {
                                            Inst.setDirect("DIRECT");
                                            Inst.setTamDir("(16bits)");
                                            if(Inst.getTextOper().matches("[0-9]+"))//Debe ser decimal
                                            {
                                             tam = Integer.parseInt(Inst.getTextOper()) * 2; //Paquetes de 4 bytes
                                             Inst.setTaman(String.valueOf(tam));
                                             Inst.setPostByteInst("");
                                             String postByte = "";
                                             for(int i = 0; i < tam; i++)
                                             {
                                                 postByte += "00 00 ";
                                                 Inst.setPostByteInst(postByte);
                                             }
                                                System.out.println("DS.W: " + postByte);
                                            }
                                        }
                                    }
                                     /***********************************************************************
                                     * Fin de DC y DS
                                     ************************************************************************/
                                }else
                                {
                                    
                                        Inst.setTextCodop("Error: no encontrado");
                                        Inst.setTipoOper("error");
                                       // Inst.setTaman("-");                                   
                                }
                                /***********************
                                    EQU
                                 ***********************/
                                if (Inst.getEsEtiqueta()== true){
                                    String aux2;
                                    if(Inst.getTextCodop().matches("EQU|equ|Equ")){
                                        Inst.setValorEQU(Inst.getTextOper());
                                        String aux3;
                                        aux3=Instruccion.convertirAHexadecimalparalatabla(Inst.getValorEQU());

                                        escribirEnTablaSim(archivoTabsim, "Absoluto", Inst.getTextEtiqueta(), aux3);
                                    }else{
                                        aux2=Instruccion.convertirAHexadecimalparalatabla(Inst.getContLog());
                                        escribirEnTablaSim(archivoTabsim, "Relativo", Inst.getTextEtiqueta(), aux2);
                                    } 
                                }
                                /***********************
                                  Fin de EQU
                                ***********************/
                                
                                if(Inst.getEsEtiqueta()){
                                    Inst.agregarEtiqueta(Inst.getTextEtiqueta());
                                }else{
                                    Inst.obtenerNumeroIncremental();
                                    String val= Integer.toString(Inst.getContador());
                                    Inst.agregarEtiqueta(val);
                                }
                                    
                                ArrayList<String> etiquetas = Inst.getEtiquetas();
                                if (Instruccion.ContieneRepetidos(etiquetas)==false) {
                                    // Si el método retorna true, muestra un mensaje de error en una ventana
                                    JOptionPane.showMessageDialog(null, "No se pueden repetir las etiquetas.", "Error", JOptionPane.ERROR_MESSAGE);
                                } else {
                                    // Continúa con el resto de tu lógica si no hay etiquetas repetidas
                                }
                                Inst.setTipoPosM(Inst.retTipoPosM(Inst.getTextCodop()));
                                escribirEnLST(archivoLST);
                                escribirEnTXT(segLec);
                                Inst.setTextEtiqueta("-");
                                Inst.setTamDir("");
                                Inst.setTextCodop("-");
                                Inst.setDirect("-");
                                Inst.setTextOper("-");
                                Inst.setPostByteInst("-");
                                Inst.setBitscinco(false);
                                bandera = false;
                            }
                        }
                    }
                }
            }//fin de primera lectura
        }//fin de try
    catch (IOException e){e.printStackTrace();}

            int indArr = 0;
            while(indArr < segLec.size())
            {
                String[] Instruccion = segLec.get(indArr).split(";");
                Inst.setTipoPosM(Instruccion[0]); //Correspone al tipo de valor/posicion
                Inst.setContLog(Instruccion[1]); //Corrresponde al valor de Contlog/valor EQU
                Inst.setTextEtiqueta(Instruccion[2]); //Corresponde a la etiqueta
                Inst.setTextCodop(Instruccion[3]); //Corresponde al codop
                Inst.setTextOper(Instruccion[4]); //Corresponde al operando
                Inst.setDirect(Instruccion[5]);//Corresponde al direccionamiento
                Inst.setTamDir(Instruccion[6]);//Corresponde al tamanyo de direccionamiento
                Inst.setTaman(Instruccion[7]);//Corresponde al tamanyo de la instruccion
                Inst.setBytesPorCal(Instruccion[8]); //Corresponde a los byte por calcular
                Inst.setPostByteInst(Instruccion[9]); //Corresponde al postByte NO calculado
                /***********************
                * Parte 4.1 IMM
                ***********************/
                if(Inst.getDirect().equals("IMM"))
                {
                    String valHex = "-";
                    long auxConv=0;
                    if(Conversor.esUnNumero(Inst.getTextOper().substring(1)))
                    {
                        auxConv = Conversor.convertirOperandoADecimal(Inst.getTextOper().substring(1));
                        valHex = Conversor.decAHex(auxConv);
                        if(Inst.getBytesPorCal().equals("1"))
                        {//Los IMM de 8 bits, son de 1 byte por calcular (ii)
                            String[] PostBCal = Inst.getPostByteInst().split("\\s+");
                            if(auxConv >= 0 && auxConv <= 255)
                            {
                                if(valHex.length()==1)valHex = "0"+valHex;
                                Inst.setPostByteInst(PostBCal[0] + " " +valHex + " ");
                            }
                                else Inst.setPostByteInst("ERROR: El operando debe ser de 1 byte");
                        
                        }
                        else if(Inst.getBytesPorCal().equals("2"))
                        {//Los IMM de 16 bits, son de 2 bytes por calcular (jj y kk)
                            String[] PostBCal = Inst.getPostByteInst().split("\\s+");
                            if(auxConv >= 0 && auxConv <= 65535)
                            {
                                   if (valHex.length() < 4) 
                                   {
                                    while(valHex.length() < 4)
                                        valHex = "0" + valHex;
                                   }
                                   valHex = valHex.substring(0, 2) + " " + valHex.substring(2);
                                   Inst.setPostByteInst(PostBCal[0] + " " + valHex + " ");
                            }else Inst.setPostByteInst("ERROR: El operando debe ser de 2 byte");
                        }
                        
                            
                    }
                    /***********************
                    * Parte 4.5 IMM con etiqueta
                    ***********************/
                    else 
                    {
                        String operEt = Inst.getTextOper().substring(1);
                        System.out.println("operEt: " +"'"+operEt+"'");
                        String valorEt = Conversor.conseguirDestino(operEt);
                        System.out.println("ValorEt: " +"'"+valorEt+"'");
                        String[] PostBCal = Inst.getPostByteInst().split("\\s+");
                        auxConv = Conversor.convADec("$"+valorEt);
                        if(Inst.getBytesPorCal().equals("1"))
                        {//Los IMM de 8 bits, son de 1 byte por calcular (ii)
                            
                            if(auxConv >= 0 && auxConv <= 255)
                            {
                                if(valorEt.length()==1)valorEt = "0"+valorEt;
                                if(valorEt.length()==4)valorEt = valorEt.substring(2);
                                Inst.setPostByteInst(PostBCal[0] + " " +valorEt + " ");
                            }
                                else Inst.setPostByteInst("ERROR: El operando debe ser de 1 byte");
                        }else if(Inst.getBytesPorCal().equals("2"))
                        {
                            if(auxConv >= 0 && auxConv <= 65535)
                            {
                                if (valHex.length() < 4) 
                                {
                                    while(valorEt.length() < 4)
                                        valorEt = "0" + valorEt;
                                }
                                valorEt = valorEt.substring(0, 2) + " " + valorEt.substring(2);
                                Inst.setPostByteInst(PostBCal[0] + " " + valorEt + " ");
                            }else Inst.setPostByteInst("ERROR: El operando debe ser de 2 bytes");
                        }
                    }
                        
                    }
                   
                    /***********************
                    * Fin de Parte 4.1 IMM
                    ***********************/
                    
                     /**********************
                     * 4.1 DIR/EXT
                     *********************/
                     if(Inst.getDirect().equals("EXT") || Inst.getDirect().equals("DIR"))
                    {
                        String[] PostBCal = Inst.getPostByteInst().split("\\s+");
                        if(Inst.comprobarEtiqueta(Inst.getTextOper()))
                        {
                            
                            String valEt = Conversor.conseguirDestino(Inst.getTextOper());
                            System.out.println("valEt: " +"'"+valEt+"'");
                            Long auxConv = Conversor.convADec("$"+valEt);
                            if (auxConv >= 0 && auxConv <= 255)
                            {
                                valEt = valEt.substring(2);
                                Inst.setDirect("DIR");
                                System.out.println("valEt: " +"'"+valEt+"'");
                                Inst.setPostByteInst(PostBCal[0] + " " + valEt + " ");
                                System.out.println("PostByte: " +"'"+Inst.getPostByteInst()+"'");
                            }else if (auxConv >= 0 && auxConv <= 65535)
                            {
                                Inst.setDirect("EXT");
                                PostBCal = Inst.getEXT().split("\\s+");
                                valEt = valEt.substring(0, 2) + " " + valEt.substring(2);
                                Inst.setPostByteInst(PostBCal[0] + " " +valEt + " ");
                            }
                        }else if (Inst.getDirect().equals("DIR"))
                        {
                            Long auxConv = Conversor.convADec(Inst.getTextOper());
                            String valHex = Conversor.decAHex(auxConv);
                            if (valHex.length() < 2)
                            {
                                valHex = "0"+valHex;
                            }
                            Inst.setPostByteInst(PostBCal[0] + " "+valHex + " ");
                        }else if (Inst.getDirect().equals("EXT"))
                        {
                            Long auxConv = Conversor.convADec(Inst.getTextOper());
                            String valHex = Conversor.decAHex(auxConv);
                            if (valHex.length() < 4)
                            {
                                while(valHex.length()<4) valHex = "0"+valHex;
                            }
                            valHex = valHex.substring(0, 2) + " " + valHex.substring(2);
                            Inst.setPostByteInst(PostBCal[0] + " " +valHex + " ");
                        }
                    }
                    /**********************
                     * 4.5 FIN DIR/EXT
                     *********************/
                     
                    
                    if(Inst.getDirect().startsWith("IDX"))
                    {
                    /**********************
                     * 4.2 IDX con acumulador
                     *********************/
                        //Este metodo utiliza la tabla A-4
                        //Determina primero si la parte izquierda es un acumulador
                        
                        if (Inst.getTextOper().startsWith("A") || Inst.getTextOper().startsWith("B")
                                || Inst.getTextOper().startsWith("D"))
                        {
                            //Solo se debe calcular un byte en IDX con acumulador
                            String[] PostBCal = Inst.getPostByteInst().split("\\s+");
                            String acum = Inst.getTextOper().substring(0,1); //Recupera solo el acumulador
                            String reg = Inst.getTextOper().substring(2);//Recupera solo el registro
                            String valAA = "--"; //Corresponde a "aa" en la forma 111rr1aa
                            String valRR = "--";// Corresponde a "rr" en la forma 111rr1aa
                            String valBin = "--"; //Almacena el valor formado de 111rr1aa
                            long auxConv = 0;//almacena el valor deciaml de 111rr1aa
                            String valHex = "";
                            //Asignacion de valor de aa
                            switch(acum)
                            {
                                case "A": valAA = "00";
                                break;
                                case "B": valAA = "01";
                                break;
                                case "D": valAA = "10";
                                break;
                                default:
                                    System.out.println("Revizar si el operando no tiene espacios extra");
                                    valAA = "--";
                                break;
                            }
                            //Asigancion del valor de registro
                            switch(reg)
                            {
                                case "X": valRR = "00";
                                break;
                                case "Y": valRR = "01";
                                break;
                                case "SP": valRR = "10";
                                break;
                                case "PC": valRR = "11";
                                break;
                                default:
                                    System.out.println("Revizar si el operando no tiene espacios extra");
                                    valRR = "--";
                                break;
                            }
                            valBin = "%111"+valRR+"1"+valAA; //111rr1aa
                            auxConv = Conversor.convADec(valBin);//Convierte a decimal
                            valHex = Conversor.decAHex(auxConv); //Convierte a hexadecimal
                            Inst.setPostByteInst(PostBCal[0] + " " + valHex + " ");
                            
                        }
                        /**********************
                        * 4.2 FIN de IDX con acumulador
                        *********************/
                        /**********************
                        * 4.2 IDX con numeros decimales del 1 al 8
                        *********************/
                        else if (Inst.getTamDir().equals("(pre)") || Inst.getTamDir().equals("(post)")) 
                        {
                            String[] PostBCal = Inst.getPostByteInst().split("\\s+");
                            String valHex = " ";
                            String partes[] = Inst.getTextOper().split(",");
                            String ladoIzq = partes[0].substring(0, partes[0].length());
                            String ladoDer = partes[1].substring(0, partes[1].length());
                            valHex = Conversor.calcularIDXPrePost(ladoDer,ladoIzq);
                            valHex = Long.toHexString(Long.parseLong(valHex, 2)).toUpperCase();
                            Inst.setPostByteInst(PostBCal[0] + " " + valHex + " ");  
                        /**********************
                        * 4.2 Fin de IDX con numeros decimales del 1 al 8
                        *********************/
                        }else if(Inst.getTamDir().equals("(5bits)"))
                        {
                            String[] PostBCal = Inst.getPostByteInst().split("\\s+");
                            String valHex = "";
                                String partes[] = Inst.getTextOper().split(",");
                                String ladoIzq = partes[0].substring(0, partes[0].length());
                                String ladoDer = partes[1].substring(0, partes[1].length());
                                valHex = Conversor.calcularIDX5B(ladoDer,ladoIzq);
                                valHex = Long.toHexString(Long.parseLong(valHex,2)).toUpperCase();
                                if(valHex.length() < 2) valHex = "0" + valHex;
                                Inst.setPostByteInst(PostBCal[0] + " " + valHex + " ");
                        }
                    }
                    /***********************
                     * 4.2 IDX1 9 bits
                     **********************/
                    if (Inst.getTamDir().equals("(9bits)")) {
                            String[] PostBCal = Inst.getPostByteInst().split("\\s+");
                            String[] partesOper = Inst.getTextOper().split(","); //Divide el operando por , (valor , registro)
                            String ladoIzq = partesOper[0]; //Corresponde al valor
                            String ladoDer = partesOper[1]; //Corresponde al registro
                            String rr = Conversor.calcularRegistros(ladoDer);
                            String s = "";
                            if (ladoIzq.startsWith("-")) s = "1";else s = "0";
                            /**
                             * rr = registro
                             * z = 0 (es pq es de 9 bits)
                             * s 
                             */
                            String valBin = "%111"+rr+"00"+s; //Arma el valor de xb
                            Long conv = Conversor.convADec(valBin);
                            String valHex = Conversor.decAHex(conv); 
                            String valFF = "";
                            conv = Conversor.convADec(ladoIzq);
                            if (Long.parseLong(ladoIzq) < -16)
                            {   
                                if (ladoIzq.equals("-256")) valFF = "00";
                                else{
                                ladoIzq = Long.toBinaryString(Long.parseLong(ladoIzq.substring(1))); //Convertimos a binario
                                ladoIzq = Conversor.complementoA2(ladoIzq);//Obtenemos el complemento C2 en binario
                                valFF = Long.toHexString(Long.parseLong(ladoIzq,2)).toUpperCase();
                                }
                                if (valFF.length() < 2) valFF = "0" + valFF;
                                Inst.setPostByteInst(PostBCal[0] + " " + valHex + " " + valFF + " ");
                            } else 
                            {
                                ladoIzq = Conversor.decAHex(conv);
                                Inst.setPostByteInst(PostBCal[0] + " " + valHex + " " + ladoIzq + " ");
                            }
                }
                    /***************************
                     * 4.2 IDX2 16 BITS
                     ***************************/
                    if (Inst.getDirect().equals("IDX2")) {
                        if (Inst.getTamDir().equals("(16bits)"))
                        {
                        String[] PostBCal = Inst.getPostByteInst().split("\\s+"); //Separa el postbyte por espacios
                        String[] partesOper = Inst.getTextOper().split(","); //Divide el operando por , (valor , registro)
                        String ladoIzq = partesOper[0]; //Corresponde al valor
                        String ladoDer = partesOper[1]; //Corresponde al registro
                        String rr = Conversor.calcularRegistros(ladoDer);
                        String valBin = "%111"+rr+"010"; //Arma el valor de xb
                        Long conv = Conversor.convADec(valBin); //Convierte en decimal
                        String valXB = Conversor.decAHex(conv);//Convierte a hexadecimal
                        conv = Conversor.convADec(ladoIzq);//Convierte en decimal el valor de la parte izquierda de la coma del operando
                        //Agregar para numeros negativos
                        String valEEFF = Conversor.decAHex(conv);
                        if(valEEFF.length()<4){//Si le faltan 0 para completar los dos bytes                                    
                        for (int i = 0; i <= 4 - (valEEFF.length()); i++)
                            valEEFF = "0"+valEEFF;}
                        String valEE = valEEFF.substring(0, 2);
                        String valFF = valEEFF.substring(2);
                        Inst.setPostByteInst(PostBCal[0]+" "+valXB+" "+valEE+" "+valFF+" ");
                    }
                }
                /**********************
                    * 4.2 Fin de IDX2
                    *********************/
                    /**********************
                    * 4.3 [IDX2] Indexado indirecto
                    *********************/
                    if (Inst.getDirect().equals("[IDX2]"))
                    {
                        String[] PostBCal = Inst.getPostByteInst().split("\\s+"); //Separa el postbyte por espacios
                        String[] partesOper = Inst.getTextOper().split(","); //Divide el operando por , (valor , registro)
                        String ladoIzq = partesOper[0].substring(1); //Corresponde al valor
                        String ladoDer = partesOper[1].toUpperCase(); //Corresponde al registro
                        int quitarCorchete = ladoDer.length();
                        ladoDer = ladoDer.substring(0, quitarCorchete - 1);
                        String rr = Conversor.calcularRegistros(ladoDer); //Devuelve el valor de rr
                        String valBin = "%111"+rr+"011"; //Arma el valor de xb
                        Long conv = Conversor.convADec(valBin); //Convierte en decimal
                        String valXB = Conversor.decAHex(conv);//Convierte a hexadecimal
                        conv = Conversor.convADec(ladoIzq);//Convierte en decimal el valor de la parte izquierda de la coma del operando 
                        //Agregar para numeros negativos
                        String valEEFF = Conversor.decAHex(conv);
                        if(valEEFF.length()<4)//Si le faltan 0 para completar los dos bytes
                        {
                            while(valEEFF.length() < 4)
                                valEEFF = "0"+valEEFF;
                        }
                        String valEE = valEEFF.substring(0, 2);
                        String valFF = valEEFF.substring(2);
                        Inst.setPostByteInst(PostBCal[0]+" "+valXB+" "+valEE+" "+valFF+" ");
                    }
                    /**********************
                    * 4.3 Fin de [IDX2] Indexado indirecto
                    *********************/
                    /**********************
                    * 4.3 [D,IDX]
                    *********************/
                    if(Inst.getDirect().equals("[D,IDX]")){
                        String valHex = " ";
                        String[] PostBCal = Inst.getPostByteInst().split("\\s+"); //Separa el postbyte por espacios
                        String[] partesOper = Inst.getTextOper().split(","); //Divide el operando por , (valor , registro)
                        String ladoDer = partesOper[1]; //Corresponde al registro
                        ladoDer = ladoDer.substring(0, ladoDer.length() - 1);
                        valHex= Conversor.calcularRegistros(ladoDer);
                        valHex = "111"+valHex+"111";
                        valHex = Long.toHexString(Long.parseLong(valHex, 2)).toUpperCase();
                        Inst.setPostByteInst(PostBCal[0] + " " + valHex+" ");
                        Inst.setTamDir("");
                    }
                    /**********************
                    * 4.3 FIN DE [D,IDX]
                    *********************/
                    /**********************
                    * 4.4 Inicio de Rel 8 bits
                    *********************/
                    if ((Inst.getDirect().equals("REL"))){
                        if (Inst.getTamDir().equals("(8bits)"))
                        {
                            String[] PostBCal = Inst.getPostByteInst().split("\\s+"); //Separa el postbyte por espacios
                            String[] InstrSig = segLec.get(indArr + 1).split(";"); //Para conseguir la posicion siguiente
                            String origen = InstrSig[1]; //Obtiene la posicion siguiente para el origen
                            String destino = Conversor.conseguirDestino(Inst.getTextOper().toUpperCase());
                            String valHex = "";
                            Long convOr = Conversor.convADec("$"+origen);
                            Long convDest = Conversor.convADec("$"+destino);
                            if (convOr > convDest)
                            {
                            //Es un salto negativo
                                Long resultado = convOr - convDest;
                            if(resultado >= 0 && resultado <= 255)//El resultado es un valor de un rango de 8bits
                            {
                                String convBin = Long.toBinaryString(resultado);//Conversion a binario del resultado
                                if(convBin.length() < 8)
                                    while(convBin.length() < 8)
                                        convBin = "0" + convBin; 
                                convBin = Conversor.complementoA2(convBin);
                                Long convDec = Conversor.convADec("%"+convBin);
                                valHex = Long.toHexString(convDec);
                                
                            }else System.out.println("El valor debe estar entre un rango de 8 bits");
                        }else if(convOr < convDest)
                        {
                            Long resultado = convDest - convOr;
                            if(resultado > 0 && resultado <= 255)//El resultado es un valor de un rango de 8bits
                            {
                                String convBin = Long.toBinaryString(resultado);//Conversion a binario del resultado
                                Long convDec = Conversor.convADec("%"+convBin);
                                valHex = Long.toHexString(convDec);
                            }else System.out.println("El valor debe estar entre un rango de 8 bits");
                        }else valHex = "00";
                        valHex = valHex.toUpperCase();
                        Inst.setPostByteInst(PostBCal[0] + " " + valHex+" ");
                    }
                }
                    /**********************
                    * 4.4 Fin de Rel 8 bits
                    *********************/
                    /**********************
                    * 4.4 REL9
                    *********************/
                    if (Inst.getDirect().equals("REL(9-bit)"))
                    {
                        String[] PostBCal = Inst.getPostByteInst().split("\\s+"); //Separa el postbyte por espacios
                        String[] InstrSig = segLec.get(indArr + 1).split(";"); //Para conseguir la posicion siguiente
                        String origen = InstrSig[1]; //Obtiene la posicion siguiente para el origen
                        String[] operando = Inst.getTextOper().split(",");
                        String rr = operando[0]; //Obtiene el registro del operando A, B, D, X, Y, SP
                        String etOper = operando[1]; //Obtiene la etiqueta a utilizar del operando
                        String destino = Conversor.conseguirDestino(etOper);
                        String valHex = "";
                        Long convOr = Conversor.convADec("$"+origen);
                        Long convDest = Conversor.convADec("$"+destino);
                        String salto = "";
                        if (convOr > convDest)
                        {
                            //Es un salto negativo
                            System.out.println("El salto es negativo");
                            Long resultado = convOr - convDest;
                            salto = "Negativo";
                            if(resultado > 0 && resultado <= 512)//El resultado es un valor de un rango de 9bits
                            {
                                String convBin = Long.toBinaryString(resultado);//Conversion a binario del resultado
                                if(convBin.length() < 8)
                                    while(convBin.length() < 8)
                                        convBin = "0" + convBin;
                                convBin = Conversor.complementoA2(convBin);
                                Long convDec = Conversor.convADec("%"+convBin);
                                valHex = Long.toHexString(convDec);
                                
                            }else System.out.println("El valor debe estar entre un rango de 9 bits");
                        }else if(convOr < convDest)
                        {
                            Long resultado = convDest - convOr;
                            salto = "Positivo";
                            if(resultado >= 0 && resultado <= 512)//El resultado es un valor de un rango de 9bits
                            {
                                String convBin = Long.toBinaryString(resultado);//Conversion a binario del resultado
                                Long convDec = Conversor.convADec("%"+convBin);
                                valHex = Long.toHexString(convDec);
                            }else System.out.println("El valor debe estar entre un rango de 9 bits");
                        }else {valHex = "00";salto = "Positivo";}
                        System.out.println("valHex: " + "'"+valHex+"'");
                        String lb = Conversor.calcularlb(rr, Inst.getTextCodop(), salto);
                        valHex = valHex.toUpperCase();
                        if (valHex.length() < 2) valHex = "0" + valHex;
                        Inst.setPostByteInst(PostBCal[0] + " " + lb + " " + valHex + " ");
                    }
                    /**********************
                    * 4.4 FIN de REL9
                    *********************/
                    /**********************
                    * 4.4 INICIO de REL 16BITS
                    *********************/
                    
                    else if( Inst.getDirect().equals("REL")&& Inst.getTamDir().equals("(16bits)") ){
                        String[] PostBCal = Inst.getPostByteInst().split("\\s+"); //Separa el postbyte por espacios
                        String[] InstrSig = segLec.get(indArr + 1).split(";"); //Para conseguir la posicion siguiente
                        String origen = InstrSig[1]; //Obtiene la posicion siguiente para el origen
                        String destino = Conversor.conseguirDestino(Inst.getTextOper().toUpperCase());
                        String valHex = "";
                        valHex = Conversor.postREL16(origen, destino);
                        valHex = s19.darforma(valHex);
                        Inst.setPostByteInst(PostBCal[0] + " " + PostBCal[1] + " " +valHex + " ");
                    }
                    /**********************
                    * 4.4 Fin de REL 16BITS
                    *********************/
                    if(Inst.getDirect().equals("INH")) Inst.setPostByteInst(Inst.getPostByteInst() + " ");
                    
                if(Inst.getTextCodop().toUpperCase().equals("ORG") || Inst.getTextCodop().toUpperCase().equals("END"))
                    Inst.setPostByteInst("-");
                indArr++;
                if(Inst.getPostByteInst().equals("-") || Inst.getPostByteInst() == null || Inst.getPostByteInst().equals("null")){}
                else S19.setPostbyte(S19.getPostbyte() + Inst.getPostByteInst());
                Tabla.agregar();
            }

        /***********************************************************************
         * Fin de segunda lectura Calculo postByte
         **********************************************************************/
        /*********************
         * Calcular S0
         ********************/
        String Hex = s19.obtenerUltimaParteDeRuta(nombreArchivo);
        String valar=s19.hexToAscii(Hex).toUpperCase();
        String cc = s19.Pares(valar);
        String ck1 = cc+valar;
        ck1 = s19.sumaPares(ck1);
        ck1 = "$"+ck1;
        Long s0 = Conversor.convADec(ck1);
        ck1 = s19.Binario8Bits(s0);
        ck1 = s19.complementoA1(ck1);
        int decimal = Integer.parseInt(ck1, 2);
        ck1 = Integer.toHexString(decimal).toUpperCase();
        valar = s19.darforma(valar);
        cc = s19.darforma(cc);
        String S0 ="S0 " + cc + " 00 00 " + valar + " " + ck1;
        S19.setS0("S0" + cc + "00 00 " + valar + ck1);
        s19tab.agregarS19("S0", cc, "00 00 ", valar, ck1);
        escrivirs19(crearS, S0);
        /*********************
         * Fin de calcular S0
         ********************/
        /*********************
         * Calcular S1
         ********************/
        String[] bytes = S19.getPostbyte().split("\\s+");
        String[] addr = Inst.getDir_inic().split("\\s+");
        
        String unAddr = addr[0] + addr[1];
        Long calAddr = Conversor.convADec("$"+unAddr);
        
        int tamBytes = bytes.length;
        int posIni = 0;
        int contS1 = 0;
        
        S19.setCc(S19.calcularCC(addr, bytes));
        System.out.println("Dir inic: " + "#"+Inst.getDir_inic()+"#");
        System.out.println("Postbyte: " + "'" + S19.getPostbyte() + "'");
        System.out.println("tamBytes: " + "'" + tamBytes + "'");
        System.out.println("CC: " + "'" + S19.getCc() + "'");
        
        do
        {
            
            if (tamBytes > 16)//Si en el arreglo quedan más de 16 bytes por calcular
            {
                String[] bytes16 = new String[16];
                String data = "";
                int contPos = 0;
                for (int i = posIni; contPos <= 15; i++)
                {    
                    bytes16[contPos] = bytes[i];
                    contPos++;
                }
                S19.setCk(S19.calcularCK(S19.getCc(), bytes16, addr));
                System.out.print("S1"+" "+S19.getCc()+" "+addr[0]+" "+addr[1]+" ");
                for (int i = 0; i < bytes16.length; i++)
                {
                    System.out.print(bytes16[i]+" ");
                    data += bytes16[i] + " ";
                }
                System.out.println(S19.getCk());
                S19.setS1(S19.getS1() + "S1"+" "+S19.getCc()+" "+addr[0] + " " + addr[1]+" "+data+S19.getCk()+"\n");
                s19tab.agregarS19("S1",S19.getCc(),addr[0] + " " + addr[1],data, S19.getCk());
                posIni += 16;
                tamBytes = tamBytes - 16;
                calAddr += 16;
                unAddr = Long.toHexString(calAddr);
                if (unAddr.length() < 4)
                    while(unAddr.length() < 4)
                        unAddr = "0"+unAddr;
                addr[0] = unAddr.substring(0,2);
                addr[1] = unAddr.substring(2);
                contS1++;
            }else
            {
                String[] restoBytes = new String[tamBytes];
                String data = "";
                int contPos = 0;
                for (int i = posIni; contPos <= restoBytes.length - 1; i++)
                {    
                    restoBytes[contPos] = bytes[i];
                    contPos++;
                }
                S19.setCc(S19.calcularCC(addr, restoBytes));
                contS1++;
                System.out.print("S1"+" "+S19.getCc()+" "+addr[0]+" "+addr[1]+" ");
                for (int i = 0; i < restoBytes.length; i++)
                {
                    System.out.print(restoBytes[i]+" ");
                    data += restoBytes[i]+" ";
                }
                S19.setCk(S19.calcularCK(S19.getCc(), restoBytes, addr));
                System.out.println(S19.getCk());
                S19.setS1(S19.getS1() + "S1"+" "+S19.getCc()+" "+addr[0]+" "+addr[1]+" "+data+S19.getCk());
                s19tab.agregarS19("S1", S19.getCc(), addr[0] + " " + addr[1], data, S19.getCk());
                tamBytes = 0;
            }
            System.out.println("\nCK: " + "#"+S19.getCk()+"#");
            System.out.println("CC: " + "#"+S19.getCc()+"#");
            System.out.println("contS1: " + "#"+contS1+"#");
            System.out.println("dirIni: " + "#"+posIni+"#");
            System.out.println("TamBytes: " + "#"+tamBytes+"#");
            
        }while(tamBytes > 0);
        //Ingresa directamente al documento .S19
        System.out.println(S19.getS1());
        escrivirs19(crearS, S19.getS1());
        /*********************
         * Fin de calcular S1
         ********************/
        /*********************
         * Calcular S5
         ********************/
        unAddr = Integer.toHexString(contS1);
        if (unAddr.length() < 4)
            while(unAddr.length() < 4)
                unAddr = "0"+unAddr;
        addr[0] = unAddr.substring(0,2);
        addr[1] = unAddr.substring(2);
        String addrConcatenada = unAddr.substring(0, 2) + unAddr.substring(2);
        String hex1 = "03"+ addrConcatenada;
        String ck = s19.sumaPares(hex1);
        ck = "$"+ck;
        Long S = Conversor.convADec(ck);
        ck = s19.Binario8Bits(S);
        ck = s19.complementoA1(ck);
        int dec1 = Integer.parseInt(ck, 2);
        ck = Conversor.decAHex(dec1);
        String s5="S5"+hex1 +ck;
        s5= s19.darforma(s5);
        S19.setS5(s5);
        escrivirs19(crearS, s5);
        s19tab.agregarS19("S5", "03", addr[0] + " " + addr[1], " ", ck);
        /*********************
         * Fin de calcular S5
         ********************/
        /*********************
         * Calcular S9
         ********************/
        if(Inst.getTextCodop().equals("END")){
            // Mostrar una ventana de diálogo para preguntar
            int opcion = JOptionPane.showOptionDialog(
            null,
            "¿Deseas S9 default o el S9 calculado?",
            "Selecciona una opción",
            JOptionPane.YES_NO_OPTION,//para la eleccion
            JOptionPane.QUESTION_MESSAGE,
            null,
            new Object[]{"S9 default", "S9 calculado"},
            "S9 default");
            // Verificar la opción seleccionada
            if (opcion == JOptionPane.YES_OPTION) {
                String valor = "S9 03 00 00 FC";
                String[] ingTab = valor.split("\\s+");
                S19.setS9(valor);
                s19tab.agregarS19(ingTab[0], ingTab[1],ingTab[2] + " " + ingTab[3], " ",ingTab[4]);
                escrivirs19(crearS, S19.getS9());
            }else if (opcion == JOptionPane.NO_OPTION) {
                String hex = "03"+Inst.getContLog();
                String ck2 = s19.sumaPares(hex);
                ck2 = "$"+ck2;
                Long s = Conversor.convADec(ck2);
                ck2 = s19.Binario8Bits(s);
                ck2 = s19.complementoA1(ck2);
                int dec = Integer.parseInt(ck2, 2);
                ck2 = Conversor.decAHex(dec);
                S19.setS9("S9"+hex +ck2);
                String formCnlog = Inst.getContLog().substring(0, 2) + Inst.getContLog().substring(2);
                formCnlog = s19.darforma(formCnlog);
                String s9 = "S9"+" 03 "+formCnlog +" "+ ck2;
                escrivirs19(crearS, s9);
                s19tab.agregarS19("S9", "03", formCnlog, " ", ck2);
            } else {
                    System.out.println("Haz cancelado la eleccion");
                }
        }
        /*********************
         * Fin de calcular S9
         *********************/
        Inst.limpiarArrEtiquetas();
        tb.setVisible(true);
        s19tab.setVisible(true);
    }
}
