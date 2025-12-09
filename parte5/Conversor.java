package parte5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;

public class Conversor 
{
    /**
     * Convierte un numero hexadecimal a decimal
     * @param hex Aqui se ingresa el parametro de la parte numerica del operando
     * No requiere una conversion previa
     * @return 
     */
    public static int hexADec(String hex) {
        String caracteresHexadecimales = "0123456789ABCDEF";
        hex = hex.toUpperCase();
        int decimal = 0;
        for (int i = 0; i < hex.length(); i++) {
            char caracter = hex.charAt(i);
            int posicionEnCaracteres = caracteresHexadecimales.indexOf(caracter);
            decimal = 16 * decimal + posicionEnCaracteres;
        }
        return decimal;
    }    
    /**
     * Convierte un numero octal a decimal
     * @param octal Aqui se ingresa el parametro de la parte numerica del operando
     * Requiere ser convertida en un int
     * @return 
     */
    public static long octADec(long octal) {
        long decimal = 0;
        int potencia = 0;
        // Ciclo infinito que se rompe cuando octal es 0
        while (true) {
            if (octal == 0) {
                break;
            } else {
                long temp = octal % 10;
                decimal += temp * Math.pow(8, potencia);
                octal = octal / 10;
                potencia++;
            }
        }
        return decimal;
    }

    public static double convertirdouble(String palabra) {
        double x;
        x = Double.parseDouble(palabra);
        return x;
    }
    /**
     * 
     * @param operando Aqui se ingresa oper.getText(). Para obtener el valor numerico
     * @return conv; Regresara el valor en decimal, segun el contenido de oper.getText()
     * Si el operando contiene "$", es un hexadecimal
     * Si el operando contiene "@", es un octal
     * Si el operando contiene "%", es un binario
     * Si el operando no contiene ninguno de los anteriores, es un decimal
     * Si el operando no es valido, regresara -260
     */
    public static long convADec(String operando)
    {
        long conv = 0;
        if(operando.startsWith("$"))
        {            
            if (operando.matches("[$0-9A-Fa-f]+")) 
                {
                    String hex = operando.substring(1, operando.length());
                    conv = Conversor.hexADec(hex);
                }
        }else if(operando.startsWith("@"))
        {
            if (operando.matches("[@0-7]+")) 
                {
                    String oct = operando.substring(1, operando.length());
                    conv = Conversor.octADec(Long.parseLong(oct));
                }
        }else if(operando.startsWith("%"))//el valor es binario
        {
            if (operando.matches("[%0-1]+")) 
                {
                    String bin = operando.substring(1, operando.length());
                    conv = Long.parseLong(bin, 2);
                }
        }else if(operando.matches("[0-9]+"))
        {
            conv = Long.parseLong(operando.substring(0, operando.length()));
        }else
        {
            conv = -260;
        }
        return conv;
        
    }
    /**
     * 
     * @param decimal Ingresa el numero en decimal (conv)
     * @return Numero hexadecimal
     */
    public static String decAHex(long valor) {
        BigInteger bigInt = BigInteger.valueOf(valor);
        String hexadecimal = bigInt.toString(16).toUpperCase();
        return hexadecimal;
    }
    /**
     * 
     * @param operando Ingresa el operando del codop
     * @return true o false
     * Si el operando es un numero hex, oct, bin o dec, retorna true
     * de lo contrario, retorna false
     */
    public static boolean esUnNumero(String operando)
    {
        if(operando.startsWith("$") ||operando.startsWith("@") 
            || operando.startsWith("%") || operando.matches("[0-9]+"))
            return true;else return false;
    }
    public static boolean esUnNumeroDecimal(String textOper) {
        return false;
    }

    /**
     * Para la conversion binario a decimal
     * Usaremos la libreria ya disponible en Java "Long"
     * Long.parseLong(Binario, 2);
     */
    /**********************
    * 4.1
    *********************/
    public static long convertirOperandoADecimal(String operando) {
        long auxConv = 0;
    
        if (operando.matches("[0-9]+")) { // Decimal
            auxConv = Conversor.convADec(operando);
        } else if (operando.startsWith("%")) { // Binario
            auxConv = Long.parseLong(operando.substring(1), 2);
        } else if (operando.startsWith("@")) { // Octal
            auxConv = Long.parseLong(operando.substring(1), 8);
        } else if (operando.startsWith("$")) { // Hexadecimal
            auxConv = Long.parseLong(operando.substring(1), 16);
        } else {
            System.out.println("Error: en el oper");
        }
    
        return auxConv;
    }
    /**********************
    * 4.2
    *********************/
    /**
     * Funcion para iDX con pre o post incremento/decremento
     * 
     * @param valorRegistro Corresponde a la parte derecha o registros X,Y,SP (PC no es una opcion valida)
     * @param valorDecimal Corresponde a la parte izquierda del operando, es un numero. Debe ser entre 
     * un valor de 1 a 8
     * @return Devuelve el valor postbyte en binario 
     */
    public static String calcularIDXPrePost(String valorRegistro,String valorDecimal) {
        String p = " ";  // mi valor p de rr1pnnnn
        boolean A2 = true;
        if (valorRegistro.startsWith("-")) {
            p = "0";  // El signo está a la izquierda
            valorRegistro = valorRegistro.substring(1);  // Elimina el signo 
        } else if (valorRegistro.endsWith("-")){
            p = "1";
            valorRegistro = valorRegistro.substring(0, valorRegistro.length() - 1);
        }else if(valorRegistro.startsWith("+")){
            A2=false;
            p="0";
            valorRegistro = valorRegistro.substring(1);  // Elimina el signo
        }else if (valorRegistro.endsWith("+")){
            A2=false;
            p = "1";  
            valorRegistro = valorRegistro.substring(0, valorRegistro.length() - 1);
        }
        String r = Conversor.calcularRegistros(valorRegistro);  
    

        valorDecimal = Conversor.decimalA4Bits(valorDecimal);
        if(A2==true){
            valorDecimal= Conversor.complementoA2(valorDecimal); 
        }else{
            int decimal = Integer.parseInt(valorDecimal, 2);//lo paso a decimal
            decimal -=1;//le resto 1
            valorDecimal = Integer.toString(decimal);//lo paso a string para la convercion 
            valorDecimal = Conversor.decimalA4Bits(valorDecimal);
        }
        // Ahora combinamos los valores r, 1, y p 
        String resultado = r + "1" + p + valorDecimal;
        return resultado;
    }
    /**********************
    * 4.2 metodo para calcular IDX 5bits
    *********************/
    /**
     * 
     * @param valorRegistro Es el valor del regitro 
     * @param valorDecimal valor en decimal de -16 a 15 
     * @return este me retorna un valor en binario que esta en string
     */
    public static String calcularIDX5B(String valorRegistro,String valorDecimal) {
        boolean A2 = true;
        if(valorDecimal.startsWith("-")){
            A2=true;
            valorDecimal=valorDecimal.substring(1);
        }else{
            A2=false;
        }
        if (valorDecimal.equals(""))
        {
            valorDecimal = "0";
            A2 = false;
        }
        String r = Conversor.calcularRegistros(valorRegistro);  
        
        if(A2==true){
            valorDecimal = Conversor.decimalA5Bits(valorDecimal);
            valorDecimal= Conversor.complementoA2(valorDecimal);
        }else
        {
            valorDecimal = Conversor.decimalA5Bits(valorDecimal);
        }
        // Ahora combinamos los valores r, 1, y p
        String resultado = r + "0" + valorDecimal;        
        return resultado;
    }
    /**********************
    * 4.2 metodo de 4 bits
    *********************/
    public static String decimalA4Bits(String valorDecimal) {
        // Convierte el valor decimal de string a entero
        int numero = Integer.parseInt(valorDecimal);
    
        // Convierte el número a su representación binaria y asegura que tenga 4 bits
        String binario = Integer.toBinaryString(numero);
        while (binario.length() < 4) {
            binario = "0" + binario;
        }
        return binario;
    }
    public static String decimalA5Bits(String valorDecimal) {
        // Convierte el valor decimal de string a entero
        int numero = Integer.parseInt(valorDecimal);
    
        // Convierte el número a su representación binaria y asegura que tenga 4 bits
        String binario = Integer.toBinaryString(numero);
        while (binario.length() < 5) {
            binario = "0" + binario;
        }
        System.out.println("Binario:" +"'"+binario+"'" );
        return binario;
    }
    /**********************
    * 4.2 metodo para el complemeto A2
    *********************/
    public static String complementoA2(String numeroBinario) {

        char[] complemento = new char[numeroBinario.length()];
    
        // Invierte los bits (0 a 1 y 1 a 0)
        for (int i = 0; i < numeroBinario.length(); i++) {
            if (numeroBinario.charAt(i) == '0') {
                complemento[i] = '1';
            } else {
                complemento[i] = '0';
            }
        }
    
        // Añade 1 al complemento
        int carry = 1;
        for (int i = numeroBinario.length() - 1; i >= 0; i--) {
            if (complemento[i] == '0' && carry == 1) {
                complemento[i] = '1';
                carry = 0;
            } else if (complemento[i] == '1' && carry == 1) {
                complemento[i] = '0';
                carry = 1;
            }
        }
    
        // Convierte el arreglo de caracteres en una cadena
        String resultado = new String(complemento);
        return resultado;
    }
    /**
     * Ingresa el registro a utilizar X/Y/SP/PC y el metodo arrojara su valor en decimal
     * @param reg El registro a calcular
     * @return El valor de rr segun el registro ingresado
     */
    public static String calcularRegistros(String reg)
    {
        String valRR = "";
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
        return valRR;
    }
    /**
     * Metodo para comparar el codop en los REL y obtener el valor que corresponde
     * @param nombreArchivo Entra el nombre del archivo para leerlo
     * @param operando es el valor a comparar 
     * @return me retornara el favol que corresponde
     */

public static String calcularSaltoNegativo(String origen, String destino) {
    try {
        int origenInt = Integer.parseInt(origen, 16);  // Convierte la cadena hexadecimal a entero en base 16
        int destinoInt = Integer.parseInt(destino, 16);

        if (origenInt == destinoInt) {
            return "00 00";
        } else if (origenInt > destinoInt) {
            int salto = origenInt - destinoInt;
            String resbin = Integer.toBinaryString(salto);
            resbin = complementoA2(resbin);
            String hexadecimal = Integer.toHexString(Integer.parseInt(resbin, 2)).toUpperCase();
            return hexadecimal;
        } else {
            return Integer.toString(destinoInt - origenInt);
        }
    } catch (NumberFormatException e) {
        // En caso de que los valores no sean cadenas hexadecimales válidas.
        // Puedes manejar el error de conversión como desees.
        // Aquí simplemente retornamos un mensaje de error como cadena.
        return "Error: Valores no son cajas hexadecimales válidas";
    }
}
/**
 * 
 * @param numBin numero binario en variable tipo cadena
 * @return numero binario en complemento 1
 */
public static String compC1(String numBin)
{
    String[] c1 = new String[numBin.length()];
    String c1ret = "";
    // Invierte los bits (0 a 1 y 1 a 0)
        for (int i = 0; i < numBin.length(); i++) 
        {
            if (numBin.charAt(i) == '0') {
                c1[i] = "1";
            } else {
                c1[i] = "0";
            }
        }
        for (int i = 0; i < c1.length; i++)
        {
         c1ret += c1[i];
        }
    return c1ret;
}
/**
 * 
 * @param registro se ingresa el registro
 * @param codop el codop para comparar 
 * @param salto si es negativo o positivo
 * @return me devuelve mi resultado
 */

    static String calcularlb(String registro, String codop, String salto) 
    {
        String lb = " ";
        try (BufferedReader br = new BufferedReader(new FileReader("TablaA6.txt"))) 
        {
            String lecturaLinea;      
            while ((lecturaLinea = br.readLine()) != null) 
            {
                String[] campos = lecturaLinea.split("\\s+");
                if (campos.length == 4) 
                {
                    String instruccion = campos[0];
                    String tipo = campos[1];
                    String relativo = campos[2];
                    if (instruccion.equals(codop) && tipo.equals(registro) && relativo.equals(salto)) 
                    {
                        lb = campos[3].trim();
                        break;
                    }
                }
            }
        } catch (IOException ex) {ex.printStackTrace();}
        return lb;
    }
    
    /**
     * Este metodo es utilzado para conseguir el valor de una etiqueta,
     * buscando en el archivo tabsim.txt (es obligatorio que este archivo exista).
     * 
     * @param etiqueta Ingresa la etiqueta a buscar en el tabsim
     * @return el valor que tiene contenido la etiqueta
     */
    static String conseguirDestino(String etiqueta)
    {
        String valor = "";
        etiqueta = etiqueta+":";
        etiqueta = etiqueta.toUpperCase();
        try (BufferedReader br = new BufferedReader(new FileReader("tabsim.txt"))) 
        {
            String lecturaLinea;      
            while ((lecturaLinea = br.readLine()) != null) 
            {
                String[] campos = lecturaLinea.split("\\s+");
                if(etiqueta.equals(campos[1].toUpperCase())) valor = campos[2];
            }
        } catch (IOException ex) {ex.printStackTrace();}
        return valor;
        
    }
public static String postREL16(String origen,String destino){
        String postbyte = " ";//Variable que guarda el postbyte de la instruccion
        String rr = " ";//Variable que guarda la parte que calculamos
        Long ori, dest,resta;//Variables auxiliares para la resta de direcciones
        ori = Conversor.convADec("$"+origen);
        dest = Conversor.convADec("$"+destino);
        if (!(destino.equals(" "))) {//si existe una direccion de memoria
    
            if (ori > dest) {//Si origen es mayor que el destino
                rr = Conversor.calcularSaltoNegativo(origen, destino);
                int decimalValue = Integer.parseInt(rr, 16);
                rr = Integer.toBinaryString(decimalValue);
                while (rr.length() < 16) {
                        rr = "0" + rr;
                    }
                    rr = Conversor.complementoA2(rr);
                    int deci = Integer.parseInt(rr, 2);
                    rr = Integer.toHexString(deci).toUpperCase();
            } 
            else if (dest > ori) {//o si el destino es mayor al origen
                resta = dest - ori;//Hace la resta correspondiente 
                if (resta <= 65535 && resta >= 0) {//valida el rango del salto positivo
                    rr = Long.toBinaryString(resta);
                    while (rr.length() < 8) {
                        rr = "0" + rr;
                    }
                    rr = Long.toHexString(resta).toUpperCase();//guarda el resultado en hexadecimal
                }//fin rango correcto
            }//fin destino mayor al origen
            else if (dest == ori) {
                rr = "00 00";
            }
            switch (rr.length()) {
            //fin no es un byte
            case 1:
            //si no es menos de un byte
                rr = "00 0".concat(rr);//completa a expresion en byte
            break;
            case 2:
                rr = "00 ".concat(rr);//completa a expresion en byte
            break;
            case 3:
                rr = "0".concat(rr);//completa a expresion en byte
            break;
            default:
            break;
            }//fin switch
        }//fin direccion valida
        postbyte = rr;
        return postbyte;
    }//Fin postbyte de lo rel 16

}