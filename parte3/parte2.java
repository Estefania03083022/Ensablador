package parte3;
import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;


public class parte2 
{
    
    static Tabla tb = new Tabla(); //Para imprimir la tabla
    static Instruccion Inst = new Instruccion(); //Objeto para el manejo de las instrucciones o lineas del asm
    static ArrayList<String> lineas = new ArrayList<String>();
    static String directivasORGyEND[] = new String[] {"-","-","-"}; //Para almacenar las directivas ORG y END
    static int pesoPr = -1; //Almacena el peso de programa en decimal
    public static void main(String[] args)
    {
        File archivoTabsim = new File("tabsim.txt");
        crearTablaSim(archivoTabsim);
        escribirEnTablaSim(archivoTabsim, "TIPO", "    SI", "     TI");
        String nombreArchivo = "P3ASM.asm";
        boolean bandera = true;
        System.out.println(nombreArchivo);
        String [] nombreLST = nombreArchivo.split("\\."); //Separa el nombre del archivo por el punto
        System.out.println(nombreLST[0]);
        System.out.print(nombreLST[1]);
        File archivoLST = new File(nombreLST[0]+".lst");//Servira para crear el archivo 
        //Con el mismo nombre que el archivo asm
        /*****************************
        * Creacion archivo lst
        ******************************/
        if(archivoLST.exists() == true){//Si el archivo existe entonces para eliminarlo
            if (archivoLST.delete()) {//para eliminar
                System.out.println("Se eliminó el archivo existente: " + archivoLST.getName());
            } else {
                System.err.println("No se pudo eliminar el archivo existente: " + archivoLST.getName());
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
                                System.out.println("Comentario\n");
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
                                System.out.println("CODOP: "+Inst.getTextCodop());
                                System.out.println("Operando: "+Inst.getTextOper());
                                System.out.println(pesoPr);

                            if(Inst.getEsEtiqueta()== true){

                            }
                                
                                /**
                                 * Segmento de codigo para determinar si es una directiva inherente
                                 */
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
                                /**
                                 * Segmento de codigo para determinar si es una directiva inmediata
                                 */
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
                                    }else if(Inst.getTextOper().startsWith("#"))
                                    {
                                        conv = Long.parseLong(Inst.getTextOper().substring(1, Inst.getTextOper().length()));
                                    }
                                    if(conv >= 0 && conv <= 255)
                                    {
                                        Inst.setDirect("IMM");
                                        Inst.setTamDir("(8bits)");
                                        Inst.setTipoOper("opr8i");
                                    }else if(conv >= 256 && conv <= 65535 && !Inst.getTextCodop().endsWith("A") && !Inst.getTextCodop().endsWith("B") && !Inst.getTextCodop().endsWith("C")
                                            && !Inst.getTextCodop().endsWith("a") && !Inst.getTextCodop().endsWith("b") && !Inst.getTextCodop().endsWith("c"))
                                    {
                                        Inst.setDirect("IMM");
                                        Inst.setTamDir("(16bits)");
                                        Inst.setTipoOper("opr16i");
                                    }else
                                    {
                                        System.out.println("ERROR: Operando fuera de rango");
                                        Inst.setDirect("Error");
                                        Inst.setTamDir("");
                                    }
                                }
                                else if(EncontarCaracter.encontarComa(Inst.getTextOper()))
                                {
                                    long conv=0;
                                    String partes[] = Inst.getTextOper().split(",");
                                    String ladoIzq = partes[0].substring(0, partes[0].length());
                                    String ladoDer = partes[1].substring(0, partes[1].length());
                                    System.out.println("Operando: " + Inst.getTextOper());
                                    System.out.println("LadoIz:" + ladoIzq + " LadoDer:" + ladoDer);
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
                                            System.out.println("LadoIz:" + ladoIzq + " LadoDer:" + ladoDer);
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
                                    }else if(ladoIzq.matches("[0-9]+") || ladoIzq.equals(" ") || ladoIzq =="")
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
                                        System.out.println("Valor de operando: "+Inst.getTextOper()+"\nValor de conv: "+conv);
                                        if(conv >= 0 && conv <= 255)
                                        {
                                            Inst.setDirect("DIR");
                                            Inst.setTamDir("(8bits)");
                                            Inst.setTipoOper("opr8a");
                                        }else if(conv >= 256 && conv <= 65535) 
                                       {
                                            Inst.setDirect("EXT");
                                            Inst.setTamDir("(16bits)");
                                            Inst.setTipoOper("opr16a");
                                            System.out.println(Inst.getTextCodop()+Inst.getTextOper());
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
                                
                              //  System.out.println(codOP.getTextEtiqueta());
                                if(extraerLineas("exelatxt.txt",Inst.getTextCodop(),lineas))
                                {
                                    /*
                                     * cadenas[0] corresponde al nombre del codop (Ejemplo: ADDA)
                                     * cadenas[1] corresponde al tipo de operando (Ejemplo: opr8a)
                                     * cadenas[2] corresponde al modo de direccionamiento (Ejemplo: DIR)
                                     * cadenas[3] corresponde al tamaño de la instruccion (Ejemplo: 3)
                                     */
                                    for (int i = 0; i < lineas.size(); i++)
                                    {
                                        String[] cadenas = lineas.get(i).split(";");
                                        if (Inst.getTextCodop().equals(cadenas[0]) && Inst.getDirect().equals(cadenas[2])) 
                                        {
                                            Inst.setTipoOper(cadenas[1]);//Inserta el tipo de operando
                                            Inst.setTaman(cadenas[3]); //Inserta el tamaño o bytes totales de la instruccion
                                        }else if(Inst.getDirect().equals("DIR") && cadenas[2].equals("REL")|| 
                                                Inst.getDirect().equals("EXT") && cadenas[2].equals("REL") )
                                        {
                                            if(Inst.getDirect().equals("EXT") && cadenas[1].equals("rel8"))
                                                Inst.setDirect("ERROR: fuera de rango");
                                            else if(Inst.getDirect().equals("DIR") && cadenas[1].equals("rel16"))
                                                Inst.setDirect("ERROR: el operando deben corresponder a 16bit");
                                            else
                                            {
                                                Inst.setTipoOper(cadenas[1]); // Insertar el tipo de operando
                                                Inst.setTaman(cadenas[3]);  //Inserta el tamaño de la instruccion
                                                Inst.setDirect(cadenas[2]);   //Inserta el modo de direccionamiento                                         
                                                
                                            }
                                            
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
                                            Inst.setDir_inic(Inst.getTextOper().substring(1)); //Agrega el valor hex del operando de org sin el signo $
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
                                        int tam = 0;
                                        if(Inst.getTextCodop().toUpperCase().endsWith(".B"))
                                        {
                                            Inst.setDirect("DIRECT");
                                            Inst.setTamDir("(8bits)");
                                            /**
                                             * Segmento de codigo para determinar si es un numero
                                             */
                                            
                                                if(EncontarCaracter.encontarComa(Inst.getTextOper()))
                                                {
                                                    Inst.setPostByteInst("");
                                                    String partes[] = Inst.getTextOper().split(",");
                                                    for(int i = 0; i < partes.length;i++)
                                                    {
                                                        long conv = Conversor.convADec(partes[i]);
                                                        if(conv >= 0 && conv < 256)
                                                        {
                                                            String postbyte = Conversor.decAHex(conv);
                                                            Inst.setPostByteInst(Inst.getPostByteInst() + " " + postbyte);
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
                                                        long conv = Conversor.convADec(Inst.getTextOper());
                                                        if(conv >= 0 && conv < 256)
                                                        {
                                                            String postbyte = Conversor.decAHex(conv);
                                                            Inst.setPostByteInst(postbyte);
                                                            tam = 1;
                                                        }else
                                                        {
                                                            System.out.println("ERROR: el tamano de los operandos no deben superar los 8bits");
                                                            Inst.setPostByteInst("Error");
                                                            tam = 0;
                                                        }
                                                    }else{tam = processDCInstruction(Inst);}
                                                }
                                            
                                        }else if(Inst.getTextCodop().toUpperCase().endsWith(".W"))
                                        {
                                           Inst.setDirect("DIRECT");
                                            Inst.setTamDir("(16bits)");

                                                if(EncontarCaracter.encontarComa(Inst.getTextOper()))
                                                {
                                                    Inst.setPostByteInst("");
                                                    String partes[] = Inst.getTextOper().split(",");
                                                    for(int i = 0; i < partes.length;i++)
                                                    {                                                
                                                        long conv = Conversor.convADec(partes[i]);
                                                        if(conv >= 0 && conv < 65536)
                                                        {
                                                            String postbyte = Conversor.decAHex(conv);
                                                            Inst.setPostByteInst(Inst.getPostByteInst() + " " + postbyte);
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
                                                            Inst.setPostByteInst(postbyte);
                                                            tam = 2;
                                                        }else
                                                        {
                                                            System.out.println("ERROR: el tamano de los operandos no deben superar los 16bits");
                                                            Inst.setPostByteInst("Error");
                                                            tam = 0;
                                                        }
                                                    }else{tam = processDCInstruction(Inst);}
                                                }
                                        }
                                        Inst.setTaman(String.valueOf(tam));
                                        System.out.println("Tamanyo de la instruccion"+Inst.getTaman());
                                    }else if(Inst.getTextCodop().toUpperCase().startsWith("DS"))
                                    {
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
                                                 postByte += "00";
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
                                                 postByte += " 00 00";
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
                                    Inst.agregarEtiqueta(Inst.getTextEtiqueta());
                                    String aux2;
                                    aux2=Instruccion.convertirAHexadecimalparalatabla(Inst.getContLog());
                                    if(Inst.getTextCodop().matches("EQU|equ|Equ")){
                                        Inst.setValorEQU(Inst.getTextOper());
                                        String aux3;
                                        aux3=Instruccion.convertirAHexadecimalparalatabla(Inst.getValorEQU());

                                        escribirEnTablaSim(archivoTabsim, "Absoluto", Inst.getTextEtiqueta(), aux3);
                                    }else{
                                        escribirEnTablaSim(archivoTabsim, "Relativo", Inst.getTextEtiqueta(), aux2);
                                    } 
                                }

                                System.out.println("aqui"+Inst.getValoresEtiqueta());
                                Inst.setTipoPosM(Inst.retTipoPosM(Inst.getTextCodop()));
                                Tabla.agregar();
                                escribirEnLST(archivoLST);
                                Inst.setTextEtiqueta("-");
                                Inst.setTamDir("");
                                Inst.setTextCodop("-");
                                Inst.setDirect("-");
                                Inst.setTextOper("-");
                                bandera = false;
                            }
                        }
                    }
                }
            }//fin
            
            tb.setVisible(true);
        }//fin de try
    catch (IOException e){e.printStackTrace();}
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

    public static void escribirEnTablaSim(File archivoTabsim, String tipo, String si, String ti) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoTabsim, true))) {

            writer.write(tipo + "\t\t" + si + "\t" + ti + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public static int processDCInstruction(Instruccion inst) {
        String textOper = inst.getTextOper();
        int tam = 0;
        
        if (inst.getTextOper() != null && !inst.getTextOper().isEmpty()) {
            if (inst.getTextOper().startsWith("\"") && inst.getTextOper().endsWith("\"")) {
                // Eliminar comillas del texto
                textOper = textOper.substring(1, textOper.length() - 1);
                tam = textOper.length(); // Obtener la longitud del texto
                
                if (inst.getTextCodop().toUpperCase().endsWith(".B")) {
                    if (tam <= 255) {
                        String hexValue = Integer.toHexString(tam); // Convertir tamaño a hexadecimal
                        inst.setPostByteInst(hexValue);
                    } else {
                        System.out.println("ERROR: el tamaño de los operandos no debe superar los 8 bits.");
                        inst.setPostByteInst("Error");
                    }
                } else if (inst.getTextCodop().toUpperCase().endsWith(".W")) {
                    if (tam <= 65535) {
                        String hexValue = Integer.toHexString(tam); // Convertir tamaño a hexadecimal
                        inst.setPostByteInst(hexValue);
                    } else {
                        System.out.println("ERROR: el tamaño de los operandos no debe superar los 16 bits.");
                        inst.setPostByteInst("Error");
                    }
                } else {
                    System.out.println("ERROR: El código de operación debe terminar con .B o .W.");
                    inst.setPostByteInst("Error");
                }
            } else {
                System.out.println("ERROR: El texto debe estar entre comillas dobles.");
                inst.setPostByteInst("Error");
                tam = 0;
            }
        } else {
            System.out.println("ERROR: El texto no debe estar vacío.");
            inst.setPostByteInst("Error");
            tam = 0;
        }
        
        return tam;
    }
}
 

 
