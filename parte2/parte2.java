package parte2;
import java.io.*;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class parte2 
{
    static classEtiqueta Etiqueta = new classEtiqueta();
    static classCodop codOP = new classCodop();
    static classOper oper = new classOper();
    static Tabla tb = new Tabla();
    static ArrayList<String> lineas = new ArrayList<String>();
    public static void main(String[] args)
    {
        String nombreArchivo = "P2ASM.asm";
        boolean bandera = true;
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) 
        {
            String linea;
            
            while ((linea = br.readLine()) != null) 
            { // Sirve para recorrer todas las lineas de texto
              // Set inicial de objetos
                Etiqueta.setText("-");
                codOP.setText("-");
                oper.setText("-");
                Etiqueta.setEsEtiqueta(false);
                codOP.setEsCodop(false);
                boolean esComentario = true;
                bandera = true;
                while (bandera) {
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
                                    Etiqueta.setText(palabra.substring(0, palabra.length()));
                                    Etiqueta.setEsEtiqueta(true);
                                    char aux = Etiqueta.getText().charAt(0); // Toma el primer caracter de etiqueta
                                    int valorASCII = (int) aux; // Para rescatar el equivalente decimal ASCII del primer
                                                                // caracter
                                    if (valorASCII >= 97 && valorASCII <= 122 || valorASCII >= 65 && valorASCII <= 90) {
                                    } else {
                                        System.out.println("Error: Una etiqueta debe iniciar con una letra.");
                                        Etiqueta.setText("Error"); // Reiniciar etiqueta
                                        Etiqueta.setEsEtiqueta(false);
                                    }
                                    if (Etiqueta.getText().length() > 8) {
                                        System.out
                                                .println("Error: Etiqueta excede la longitud maxima de 8 caracteres.");
                                        Etiqueta.setText("Error"); // Reiniciar etiqueta
                                        Etiqueta.setEsEtiqueta(false);
                                    }
                                } else if (palabra.matches("[A-Za-z.]+") && codOP.getEsCodop() == false) {// Validacion del codop
                                    // codop = palabra;
                                    codOP.setText(palabra);
                                    codOP.setEsCodop(true);
                                    if (!codOP.getText().matches("[A-Za-z.]+")) {
                                        System.out.println(
                                                "Error: Codop debe estar compuesto unicamente por letras o un punto.");
                                        codOP.setText("Error");
                                        // Reiniciar codop
                                        codOP.setEsCodop(false);
                                    }
                                    if (codOP.getText().length() > 5) {
                                        System.out.println("Error: Codop excede la longitud maxima de 5 caracteres.");
                                        codOP.setText("Error");
                                        ; // Reiniciar codop
                                        codOP.setEsCodop(false);
                                    }
                                } else if (!palabra.startsWith("  ")) 
                                { // Se utiliza para validar si es un operando. operando = palabra;
                                        oper.setText(palabra);
                                        oper.setEsOperando(true);
                                }else{oper.setText("-");oper.setEsOperando(false);}
                            }
                            if (Etiqueta.getEsEtiqueta() == false && codOP.getEsCodop() == false || esComentario == false) {
                                bandera = false;
                                System.out.println("ERROR");
                                System.out.println("\n________________________________\n");
                            } else {
                                System.out.println("CODOP: "+codOP.getText());
                                System.out.println("Operando: "+oper.getText());
                       /**
 * Este bloque de código verifica si el operador es un signo "-" y establece la bandera 'esOperando' en false si es verdadero.
 */
if (oper.getText().equals("-")) {
    oper.setEsOperando(false);
}

/**
 * Este bloque de código determina si el operando es una directiva o no.
 * Si el operando es "END", establece la dirección en "DIRECT", de lo contrario, en "INH".
 */
if (!oper.getEsOperando()) {
    if (codOP.getText().equals("END")) {
        codOP.setDirect("DIRECT");
    } else {
        codOP.setDirect("INH");
        codOP.setTamDir("");
    }
}

/**
 * Segmento de código para determinar si el operando es una directiva inmediata.
 */
else if (oper.getText().startsWith("#")) {
    long conv = 0;
    if (oper.getText().startsWith("#$")) {
        // Si el operando comienza con "#$" y es una cadena hexadecimal válida, conviértelo a decimal.
        if (oper.getText().matches("[0-9A-Fa-f]+")) {
            String hex = oper.getText().substring(2, oper.getText().length());
            conv = Conversor.hexADec(hex);
        }
    } else if (oper.getText().startsWith("#%")) {
        // Si el operando comienza con "#%" y es una cadena binaria válida, conviértelo a decimal.
        if (oper.getText().matches("[0-1]+")) {
            String bin = oper.getText().substring(2, oper.getText().length());
            conv = Long.parseLong(bin, 2);
        }
    } else if (oper.getText().startsWith("#@")) {
        // Si el operando comienza con "#@" y es una cadena octal válida, conviértelo a decimal.
        if (oper.getText().matches("[0-7]+")) {
            String oct = oper.getText().substring(2, oper.getText().length());
            conv = Conversor.octADec(Long.parseLong(oct));
        } else if (oper.getText().startsWith("#")) {
            // Si el operando comienza con "#" pero no coincide con los formatos anteriores, asume que es decimal.
            conv = Long.parseLong(oper.getText().substring(1, oper.getText().length()));
        }
    }

    // Ahora, verificamos el valor convertido y establecemos la dirección y el tamaño de acuerdo al rango.
    if (conv >= 0 && conv <= 255) {
        codOP.setDirect("IMM");
        codOP.setTamDir("(8bits)");
        oper.setTipoOper("opr8i");
    } else if (conv >= 256 && conv <= 65535 && !codOP.getText().endsWith("A")
            && !codOP.getText().endsWith("B") && !codOP.getText().endsWith("C")
            && !codOP.getText().endsWith("a") && !codOP.getText().endsWith("b")
            && !codOP.getText().endsWith("c")) {
        codOP.setDirect("IMM");
        codOP.setTamDir("(16bits)");
        oper.setTipoOper("opr16i");
    } else {
        // Si el valor está fuera de rango, establecemos una indicación de error.
        System.out.println("ERROR: Operando fuera de rango");
        codOP.setDirect("Error");
        codOP.setTamDir("");
    }
}


                                else if(EncontarCaracter.encontarComa(oper.getText()))
                                {
                                    long conv = 0; // Inicializa una variable 'conv' para almacenar un valor convertido.
                                    String partes[] = oper.getText().split(","); // Divide el operando en dos partes, separadas por coma.
                                    String ladoIzq = partes[0].substring(0, partes[0].length()); // Obtiene el lado izquierdo del operando.
                                    String ladoDer = partes[1].substring(0, partes[1].length()); // Obtiene el lado derecho del operando.
                                    System.out.println("Operando: " + oper.getText()); // Imprime el operando original.
    System.out.println("LadoIz:" + ladoIzq + " LadoDer:" + ladoDer); // Imprime los lados izquierdo y derecho del operando.

    // Verifica si el lado izquierdo es un registro válido (A, a, B, b, D, d, X, x, Y, y, SP, sP, Sp)
    // y si el lado derecho comienza con '$' o tiene al menos 3 caracteres alfanuméricos.
    if (ladoIzq.matches("A|a|B|b|D|d|X|x|Y|y|SP|sP|Sp") && (ladoDer.startsWith("$") || ladoDer.length() >= 3 && ladoDer.matches("[A-Z|a-z|0-9]+"))) {
        // Estamos en el caso de REL (Relativo) o registros de índice.

        if (ladoDer.startsWith("$")) {
            String hex = ladoDer.substring(1, ladoDer.length());                                     
                codOP.setDirect("REL(9-bit)"); // Establece la dirección como relativa de 9 bits.
                codOP.setTamDir(""); // No tiene tamaño especificado.
                oper.setTipoOper("rel9"); // Establece el tipo de operación como relativa de 9 bits.
        } else if (ladoDer.length() >= 3 && ladoDer.matches("[A-Z|a-z|0-9]+")) {
            codOP.setDirect("REL(9-bit)"); // Establece la dirección como relativa de 9 bits.
            codOP.setTamDir(""); // No tiene tamaño especificado.
            oper.setTipoOper("rel9"); // Establece el tipo de operación como relativa de 9 bits.
        }else {
            codOP.setDirect("Error: operando incorrecto"); // Establece un mensaje de error.
            codOP.setTamDir(""); // No tiene tamaño especificado.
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
                                                    // Verifica si el valor convertido está en el rango de 0 a 65535.
                                                    if (conv >= 0 && conv <= 65535) {
                                                        codOP.setDirect("[IDX2]"); // Establece la dirección como [IDX2].
                                                        codOP.setTamDir("(16bits)"); // Establece el tamaño como 16 bits.
                                                        oper.setTipoOper("[oprx16,xysp]"); // Establece el tipo de operación.
                                                    }else {
                                                        System.out.println("ERROR: Operando fuera de rango");
                                                        codOP.setDirect("Error"); // Establece un mensaje de error.
                                                        codOP.setTamDir("-");
                                                    }
                                                }else {
                                                    System.out.println("ERROR: Operando no válido. Debe ser X, Y, SP, PC");
                                                    codOP.setDirect("Error"); // Establece un mensaje de error.
                                                    codOP.setTamDir("-");
                                                }
                                            /**
                                            * Segmento de codigo para determinar si es una directiva [D,IDX]
                                            */
                                            }else if (ladoIzq.matches("D|d")) {
                                                if (ladoDer.matches("X|Y|x|y|SP|sp|pc|PC|sP|Sp|pC|Pc")) {
                                                    // Estamos verificando si el lado izquierdo es "D" o "d" (registro D) 
                                                    // y si el lado derecho es un registro válido (X, Y, x, y, SP, sp, pc, PC, sP, Sp, pC, Pc).
                                                    
                                                    codOP.setDirect("[D,IDX]"); // Establece la dirección como [D,IDX].
                                                    codOP.setTamDir("-"); // No tiene tamaño especificado.
                                                    oper.setTipoOper("[D,xysp]"); // Establece el tipo de operación como [D,xysp].
                                                } else {
                                                    System.out.println("ERROR: Operando no válido. Debe ser X, Y, SP, PC");
                                                    codOP.setDirect("Error"); // Establece un mensaje de error.
                                                    codOP.setTamDir("-");
                                               } 
                                            }else {
                                                System.out.println("ERROR: Operando no válido. Debe ser D o un número");
                                                codOP.setDirect("Error"); // Establece un mensaje de error.
                                                codOP.setTamDir("-");
                                            }
                                        } else {
                                            System.out.println("ERROR: Operando no válido. Falta cerrar corchete");
                                            codOP.setDirect("Error"); // Establece un mensaje de error.
                                            codOP.setTamDir("-");
                                        }
                                        
                                    /**
                                     * Segmento de codigo, no tiene corchetes IDX, IDX1, IDX2, pre/post/ acum
                                     */
                                    //** Es un numero **//
                                    }else if(ladoIzq.matches("-?[0-9]+") || ladoIzq.equals(" ") || ladoIzq =="")
                                    {    
                                        if(ladoIzq.equals(" ") || ladoIzq == ""){conv = 0;}
                                        else{conv = Long.parseLong(ladoIzq);}
                                        if (ladoDer.startsWith("+") || ladoDer.startsWith("-")) {
                                            // Verificamos si el lado derecho comienza con un signo "+" o "-" (IDX con modo de direccionamiento "pre").
                                            if (ladoDer.substring(1).matches("X|x|Y|y|SP|sp|Sp|sP")) {
                                                // Verificamos si el resto del lado derecho coincide con un registro válido (X, Y, SP, sP).
                                                if (conv >= 1 && conv <= 8) {
                                                    codOP.setDirect("IDX"); // Establece la dirección como "IDX".
                                                    codOP.setTamDir("(pre)"); // Establece el tamaño de dirección como "(pre)".
                                                    oper.setTipoOper("oprx0_xysp"); // Establece el tipo de operación como "oprx0_xysp".
                                                }else {
                                                    System.out.println("ERROR: Operando fuera de rango");
                                                    codOP.setDirect("Error"); // Establece un mensaje de error.
                                                    codOP.setTamDir("-");
                                                }
                                            } else {
                                                codOP.setDirect("Error: Registro ingresado incorrecto"); // Establece un mensaje de error. 
                                        }
                                    }else if (ladoDer.endsWith("+") || ladoDer.endsWith("-")) {
                                        // Verificamos si el lado derecho termina con un signo "+" o "-" (IDX con modo de direccionamiento "post").
                                        if (ladoDer.substring(0, ladoDer.length() - 1).matches("X|x|Y|y|SP|sp|Sp|sP")) {
                                            // Verificamos si el resto del lado derecho coincide con un registro válido (X, Y, SP, sP).
                                            if (conv >= 1 && conv <= 8) {
                                                codOP.setDirect("IDX"); // Establece la dirección como "IDX".
                                                codOP.setTamDir("(post)"); // Establece el tamaño de dirección como "(post)".
                                                oper.setTipoOper("oprx0_xysp"); // Establece el tipo de operación como "oprx0_xysp".
                                            } else {
                                                System.out.println("ERROR: Operando fuera de rango");
                                                codOP.setDirect("Error"); // Establece un mensaje de error.
                                                codOP.setTamDir("-");
                                            }
                                        } else {
                                            codOP.setDirect("Error: Registro ingresado incorrecto"); // Establece un mensaje de error.
                                        }
                                    } else if (ladoDer.matches("X|x|Y|y|SP|sp|PC|pc|sP|Sp|pC|Pc")) {
                                        // Verificamos si el lado derecho coincide con un registro válido (X, Y, SP, PC, sP, pC).
                                        if (conv >= -16 && conv <= 15) {
                                            codOP.setDirect("IDX"); // Establece la dirección como "IDX".
                                            codOP.setTamDir("(5bits)"); // Establece el tamaño de dirección como "(5bits)".
                                            oper.setTipoOper("oprx5"); // Establece el tipo de operación como "oprx5".
                                        } else if (conv >= -256 && conv <= -17 || conv >= 16 && conv <= 255) {
                                            codOP.setDirect("IDX1"); // Establece la dirección como "IDX1".
                                            codOP.setTamDir("(9bits)"); // Establece el tamaño de dirección como "(9bits)".
                                            oper.setTipoOper("oprx9"); // Establece el tipo de operación como "oprx9".
                                        } else if (conv >= 256 && conv <= 65535) {
                                            codOP.setDirect("IDX2"); // Establece la dirección como "IDX2".
                                            codOP.setTamDir("(16bits)"); // Establece el tamaño de dirección como "(16bits)".
                                            oper.setTipoOper("oprx16"); // Establece el tipo de operación como "oprx16".
                                        } else {
                                            System.out.println("ERROR: Operando fuera de rango");
                                            codOP.setDirect("Error"); // Establece un mensaje de error.
                                            codOP.setTamDir("-");
                                        }
                                    } else {
                                        System.out.println("ERROR: Operando no válido. Debe ser X, Y, SP, PC, sP, pC, o tener un formato correcto");
                                        codOP.setDirect("Error"); // Establece un mensaje de error.
                                        codOP.setTamDir("-");
                                    }}

                                    
                                    //** No es un numero **// ** Acumulador ** //
                                    else if (ladoIzq.matches("A|a|B|b|D|d")) {
                                        // Si el lado izquierdo corresponde a un registro (A, B, D)...
                                        if (ladoDer.matches("X|x|Y|y|SP|sp|PC|pc|sP|Sp|pC|Pc")) {
                                            // Si el lado derecho corresponde a un registro válido (X, Y, SP, PC, sP, pC),
                                            // se considera un modo de direccionamiento "IDX" con "acumulador".
                                            codOP.setDirect("IDX"); // Establece la dirección como "IDX".
                                            codOP.setTamDir("(acumulador)"); // Establece el tamaño de dirección como "(acumulador)".
                                        } else {
                                            System.out.println("ERROR: Operando no válido. Debe ser X, Y, SP, PC, sP, pC, o tener un formato correcto");
                                            codOP.setDirect("Error"); // Establece un mensaje de error.
                                            codOP.setTamDir("-");
                                        }
                                    } else {
                                        System.out.println("ERROR: Operando no válido. Debe ser un registro A, B, D o un número");
                                        codOP.setDirect("Error"); // Establece un mensaje de error.
                                        codOP.setTamDir("");
                                    }
                                }
                                    // Aquí empieza la parte para el caso en que no hay coma en el operando.
                                    else {
                                        if (oper.getText().matches("[$|%|@|0-9|A-F|a-f]+")) {
                                            // Si el operando es una cadena que representa un número hexadecimal, binario, octal o decimal...
                                            long conv = 0;
                                            conv = Conversor.convADec(oper.getText()); // Convierte la cadena en un valor decimal.
                                            System.out.println("Valor de operando: " + oper.getText() + "\nValor de conv: " + conv);
                                            if (conv >= 0 && conv <= 255) {
                                                codOP.setDirect("DIR"); // Establece la dirección como "DIR".
                                                codOP.setTamDir("(8bits)"); // Establece el tamaño de dirección como "(8bits)".
                                                oper.setTipoOper("opr8a"); // Establece el tipo de operación como "opr8a".
                                            } else if (conv >= 256 && conv <= 65535) {
                                                codOP.setDirect("EXT"); // Establece la dirección como "EXT".
                                                codOP.setTamDir("(16bits)"); // Establece el tamaño de dirección como "(16bits)".
                                                oper.setTipoOper("opr16a"); // Establece el tipo de operación como "opr16a".
                                            }
                                        } else if (oper.getText().matches("[A-Za-z0-9_]+")) {
                                            // Si el operando es una cadena que representa el nombre de una etiqueta...
                                            if (oper.getText().length() <= 5) {
                                                codOP.setDirect("REL"); // Establece la dirección como "REL".
                                                if (codOP.getText().startsWith("B") || codOP.getText().startsWith("b")) {
                                                    codOP.setTamDir("(8bits)"); // Si la operación comienza con "B" o "b", el tamaño es "(8bits)".
                                                } else if (codOP.getText().startsWith("L") || codOP.getText().startsWith("l")) {
                                                    codOP.setTamDir("(16bits)"); // Si la operación comienza con "L" o "l", el tamaño es "(16bits)".
                                                }
                                            }
                                        } else {
                                            System.out.println("ERROR: Operando fuera de rango");
                                            codOP.setDirect("Error"); // Establece un mensaje de error.
                                            codOP.setTamDir("");
                                        }
                                    
                                        // Aquí se manejan casos específicos relacionados con algunas operaciones como "ORG", "END" y "EQU".
                                        if (codOP.getText().matches("ORG|org") || codOP.getText().matches("END|end") || codOP.getText().matches("EQU|equ")) {
                                            codOP.setDirect("DIRECT"); // Establece la dirección como "DIRECT".
                                            codOP.setTamDir("");
                                            codOP.setTaman("-");
                                        }
                                    }
                            
                                
                              //  System.out.println(codOP.getText());
                              if (extraerLineas("exelatxt.txt", codOP.getText(), lineas)) {
                                // Verifica si se pueden extraer líneas del archivo "exelatxt.txt" relacionadas al código de operación.
                                for (int i = 0; i < lineas.size(); i++) {
                                    String[] cadenas = lineas.get(i).split(";");
                                    // Divide cada línea en partes usando el punto y coma como separador.
                            
                                    if (codOP.getText().equals(cadenas[0]) && codOP.getDirect().equals(cadenas[2])) {
                                        // Si el código de operación y la dirección coinciden con la línea actual...
                                        oper.setTipoOper(cadenas[1]); // Establece el tipo de operación según el archivo.
                                        codOP.setTaman(cadenas[3]); // Establece el tamaño de dirección según el archivo.
                                    } else if ((codOP.getDirect().equals("DIR") && cadenas[2].equals("REL")) || 
                                               (codOP.getDirect().equals("EXT") && cadenas[2].equals("REL"))) {
                                        // Si la dirección es "DIR" o "EXT" y la dirección en el archivo es "REL"...
                                        if (codOP.getDirect().equals("EXT") && cadenas[1].equals("rel8"))
                                            codOP.setDirect("ERROR: fuera de rango"); // Establece un mensaje de error si es "EXT" y "rel8".
                                        else if (codOP.getDirect().equals("DIR") && cadenas[1].equals("rel16"))
                                            codOP.setDirect("ERROR: el operando debe corresponder a 16 bits"); // Establece un mensaje de error si es "DIR" y "rel16".
                                        else {
                                            oper.setTipoOper(cadenas[1]); // Establece el tipo de operación según el archivo.
                                            codOP.setTaman(cadenas[3]); // Establece el tamaño de dirección según el archivo.
                                            codOP.setDirect(cadenas[2]); // Establece la dirección según el archivo.
                                        }
                                    }
                                }
                            } else {
                                codOP.setText("Error: no encontrado"); // Establece un mensaje de error si no se encontraron líneas.
                                oper.setTipoOper("error"); // Establece el tipo de operación como "error".
                                codOP.setTaman("-");
                            }
                            Tabla.agregar(); // Agrega datos a una tabla (no se muestra en este fragmento de código).
                            Etiqueta.setText("-");
                            codOP.setText("-");
                            codOP.setTaman("-");
                            codOP.setDirect("-");
                            oper.setText("-");
                            bandera = false;
                            
                            }
                        }
                    }
                }

            }
            tb.setVisible(true);
        }catch (IOException e){e.printStackTrace();}
    }
    //poner extraer lineas
   public static boolean extraerLineas(String nombreArchivo, String codop, ArrayList<String> cadenas) {
    // Esta función toma el nombre del archivo, el código de operación y una lista de cadenas como argumentos.

    int i = 0; // Se inicializa un contador para el índice de la lista de cadenas.

    try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
        // Se utiliza un bloque try-with-resources para abrir y leer el archivo de texto.
        String linea;
        while ((linea = br.readLine()) != null) {
            // Lee una línea del archivo y la almacena en la variable 'linea'.

            if (linea.startsWith(codop)) {
                // Comprueba si la línea actual comienza con el código de operación buscado.

                cadenas.add(i, linea); // Agrega la línea a la lista de cadenas.
                i++; // Incrementa el contador de índice.
            }
        }
    } catch (IOException e) {
        System.err.println("Error al leer el archivo: " + e.getMessage());
        // En caso de error de lectura, se imprime un mensaje de error en la consola.
    }

    // Finalmente, se verifica si la lista de cadenas está vacía y se devuelve 'true' si contiene al menos una línea, de lo contrario, se devuelve 'false'.
    if (cadenas.isEmpty()) {
        return false;
    } else {
        return true;
    }
}
}
