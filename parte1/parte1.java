package parte1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class parte1 {

    public static void main(String[] args) {
        classEtiqueta Etiqueta = new classEtiqueta();
        classCodop codOP = new classCodop();
        classOper oper = new classOper();
        String nombreArchivo = "P1ASM.asm";
        boolean bandera = true;
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;

            while ((linea = br.readLine()) != null) { // Sirve para recorrer todas las lineas de texto
                                                      // Set inicial de objetos
                Etiqueta.setText(null);
                codOP.setText(null);
                oper.setText(null);
                Etiqueta.setEsEtiqueta(true);
                codOP.setEsCodop(true);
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
                                    Etiqueta.setText(palabra.substring(0, palabra.length() - 1));
                                    char aux = Etiqueta.getText().charAt(0); // Toma el primer caracter de etiqueta
                                    int valorASCII = (int) aux; // Para rescatar el equivalente decimal ASCII del primer
                                                                // caracter
                                    if (valorASCII >= 97 && valorASCII <= 122 || valorASCII >= 65 && valorASCII <= 90) {
                                    } else {
                                        System.out.println("Error: Una etiqueta debe iniciar con una letra.");
                                        Etiqueta.setText("Error"); // Reiniciar etiqueta
                                        Etiqueta.setEsEtiqueta(false);
                                    }
                                    if (Etiqueta.getText().length() >= 8) {
                                        System.out
                                                .println("Error: Etiqueta excede la longitud maxima de 8 caracteres.");
                                        Etiqueta.setText("Error"); // Reiniciar etiqueta
                                        Etiqueta.setEsEtiqueta(false);
                                    }
                                } else if (palabra.matches("[A-Za-z.]+")) {// Validacion del codop
                                    // codop = palabra;
                                    codOP.setText(palabra);
                                    if (!codOP.getText().matches("[A-Za-z.]+")) {
                                        System.out.println(
                                                "Error: Codop debe estar compuesto unicamente por letras o un punto.");
                                        codOP.setText("Error");
                                        ; // Reiniciar codop
                                        codOP.setEsCodop(false);
                                    }
                                    if (codOP.getText().length() >= 5) {
                                        System.out.println("Error: Codop excede la longitud maxima de 5 caracteres.");
                                        codOP.setText("Error");
                                        ; // Reiniciar codop
                                        codOP.setEsCodop(false);
                                    }
                                } else if (palabra.startsWith("@") || palabra.startsWith("%") || palabra.startsWith("$")
                                        || palabra.matches("[0-9]+")) { // Se utiliza para validar si es un operando = palabra
                                        if(palabra.startsWith("@")){
                                            //Es un octal
                                        }else if(palabra.startsWith("%")){
                                            //Es un binario
                                        }else if(palabra.startsWith("$")){
                                            //Es un hexadecimal
                                        }                                                             
                        
                                    oper.setText(palabra);
                                } else if (palabra.matches("[A-Za-z;]+")) {
                                    System.out.println("Comentario");
                                }
                            }
                            if (Etiqueta.getEsEtiqueta() == false || codOP.getEsCodop() == false || esComentario == false) {
                                bandera = false;
                                System.out.println("ERROR");
                                System.out.println("\n________________________________\n");
                            } else {
                                // Imprimir el resultado
                                System.out.println("Etiqueta: " + Etiqueta.getText());
                                System.out.println("Codop: " + codOP.getText());
                                System.out.println("Operando: " + oper.getText());
                                System.out.println("________________________________");
                                bandera = false;
                            }
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
