package parte5;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/**
 *
 * @author DELL
 */
public class s19 
{
    String data;
    String addr;
    String cc;
    String ck;
    String postbyte;
    String S0;
    String S5;
    String S9;
    String S1;

    public String getS1() {
        return S1;
    }

    public void setS1(String S1) {
        this.S1 = S1;
    }

    public s19() {
    }

    public String getPostbyte() {
        return postbyte;
    }
    public String getS0() {
        return S0;
    }

    public String getS5() {
        return S5;
    }

    public void setS5(String S5) {
        this.S5 = S5;
    }
    
    
    public void setS0(String S0) {
        this.S0 = S0;
    }
    public String getS9() {
        return S9;
    }

    public void setS9(String S9) {
        this.S9 = S9;
    }
    public void setPostbyte(String postbyte) {
        this.postbyte = postbyte;
    }

    public String getAddr() {
        return addr;
    }

    public void setAddr(String addr) {
        this.addr = addr;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
    
    public String getCc() {
        return cc;
    }

    public void setCc(String cc) {
        this.cc = cc;
    }

    public String getCk() {
        return ck;
    }

    public void setCk(String ck) {
        this.ck = ck;
    }
    /**
     * A partir del nombre del archivo, calcula la "data" correspondiente.
     * @param nombreArchivo Ingresa el nombre del archivo para el calculo de data
     * @return El calculo de data segun el nombre del archivo 
     * (Alcamenar en obj.setData())
     */
    public static String archivoAHex(String nombreArchivo)
    {
        String data = "";
        return data;
    }
    /**
     * IMPORTANTE: Idealmente no se deben ingresar más de 16 bytes en data
     * @param cc Ingresa el valor de cc (getCC)
     * @param data Ingresa el valor de data (getData)
     * @param addr Ingresa el valor de addr
     * @return Regresa el valor de ck (almacenar en .setCK)
     */
    public String calcularCK(String cc, String[] data, String[] addr)
    {
        String ck = "";
        long decCC;
        long[] dataNum = new long[data.length];
        long[] addrNum = new long[addr.length];
        long binC1 = 0;
        long resultado = 0;
        int contador = 0;
        decCC = Conversor.convADec("$"+cc);
        //Convierte a decimal la data
        System.out.println("************DATA A DECIMAL**********************");
        while (contador < data.length)
        {
            dataNum[contador] = Conversor.convADec("$"+data[contador]);
            System.out.print(dataNum[contador]+" ");
            contador++;
        }
        contador = 0;//reinica contador
        //Convierte a decimal el address
        System.out.println("\n************ADDR A DECIMAL**********************");
        while (contador < addr.length)
        {
            addrNum[contador] = Conversor.convADec("$"+addr[contador]);
            System.out.print(addrNum[contador]+" ");
            contador++;
        }
        contador = 0;
        //Suma la data
        System.out.println("\n************RESULTADO**********************");
        while(contador < dataNum.length)
        {
           resultado += dataNum[contador];
           contador++;
        }
        System.out.println("Resultado: "+resultado);
        contador = 0;
        //Suma el addr con la data
        while(contador < addrNum.length)
        {
           resultado += addrNum[contador];
           contador++;
        }
        System.out.println("************+CC**********************");
        resultado += decCC; //Al final suma CC
        System.out.println("Resultado + cc: "+resultado);
        ck = Long.toHexString(resultado);//Convierte a hexadecimal
        //Eliminacion del high-byte (se queda con el low byte)
        binC1 = Long.parseLong(ck, 16);//Convierte a decimal
        ck = Long.toBinaryString(binC1);//Convierte a binario
        ck = Conversor.compC1(ck);//Aplica complemento C1
        resultado = Conversor.convADec("%"+ck);//Convierte a decimal
        ck = Long.toHexString(resultado);//Convierte a hexadecimal
        if (ck.length() < 4)
            while(ck.length() < 4)
                ck = "0"+ck;
        ck = ck.toUpperCase();
        ck = ck.substring(2);
        return ck;
    }
    /**
     * 
     * @param addr valor del addr en arreglo
     * @param data valor de la data en arreglo 
     * @return valor de cc en hexadecimal
     */
    public String calcularCC(String[] addr, String[] data)
    {
        String cc = "";
        int byteAddr = addr.length;
        int byteData = data.length;
        int resultado = byteAddr + byteData + 1;
        if (resultado > 19) resultado = 19;
        cc = Integer.toHexString(resultado);
        if (cc.length() < 2)
            cc = "0"+cc;
        cc = cc.toUpperCase();
        return cc;
    }
    /**
     * 
     * @param archivoS19 Ingresa el archivoS19 que esta en el codigo principal
     */
    public void crearS19(File archivoS19)
    {
        /*****************************
        * Creacion archivo S19
        ******************************/
        if(archivoS19.exists() == true){//Si el archivo existe entonces para eliminarlo
            if (archivoS19.delete()) {//para eliminar
                System.out.println("Se eliminó el archivo existente: " + archivoS19.toString());
            } else {
                System.err.println("No se pudo eliminar el archivo existente: " + archivoS19.toString());
                return;  // porsi no se elimina
            }
        }else{
        try
        {
            archivoS19.createNewFile();
            System.out.println("Se creo el archivo: "+archivoS19.getName()); 
        }catch(IOException e) {e.printStackTrace();}   
        }
        /*****************************
        * Fin de creacion archivo S19
        ******************************/
    }



    /**
     * 
     * @param ruta entra la ruta del archivo
     * @return retorna la ultima parte de esta ruta que es nuetsro .asm
     */
    public static String obtenerUltimaParteDeRuta(String ruta) {
        File file = new File(ruta);

        // Obtén el nombre del archivo (última parte de la ruta)
        String nombreArchivo = file.getName();

        return nombreArchivo;
    }

    /**
     * 
     * @param hex entra el nombre del archivo
     * @return devuelve un string donde este es el nombre del archivo pero 
     * en hexadecimal
     */
    public static String hexToAscii(String hex) {
        StringBuilder hexValues = new StringBuilder();
        for (int i = 0; i < hex.length(); i++) {
            // Convierte cada carácter a su valor hexadecimal
            int decimalValue = hex.charAt(i);
            String hexValue = Integer.toHexString(decimalValue);
            
            // Agrega el valor hexadecimal al resultado
            hexValues.append(hexValue);
        }
        return hexValues.toString();
    }
    
    public static String Pares(String hex) {
        // Contar la cantidad de pares
        int cantidadDePares = hex.length() / 2;

        // Sumar tres a la cantidad de pares
        int resultado = cantidadDePares + 3;

        // resultado hexadecimal con ceros a la izquierda si es necesario
        String resultadoHex = Integer.toHexString(resultado).toUpperCase();
        for (int i = resultadoHex.length(); i < 2; i++) {
            resultadoHex = "0" + resultadoHex;
        }

        // Retornar el resultado en formato hexadecimal
        return resultadoHex;
    }

    public static String sumaPares(String hex) {
        

        // Separar el número hexadecimal por pares y colocarlo en un arreglo
        String[] pares = new String[hex.length() / 2];
        for (int i = 0, j = 0; i < hex.length(); i += 2, j++) {
            pares[j] = hex.substring(i, i + 2);
        }

        // Sumar los pares de dígitos consecutivos
        int suma = 0;
        for (String par : pares) {
            suma += Integer.parseInt(par, 16);
        }

        // Obtener los últimos dos dígitos del resultado hexadecimal
        suma %= 256; // Tomar solo el byte menos significativo

        //  resultado hexadecimal 
        return Integer.toHexString(suma).toUpperCase();
    }

    public static String Binario8Bits(long valor) {
        // Convertir a binario
        String binario = Long.toBinaryString(valor);

        // Ajustar a 8 bits
        int longitudBinario = binario.length();
        if (longitudBinario > 8) {
            // Si el binario tiene más de 8 bits
            binario = "Eror";
        } else {
            // Si el binario tiene menos de 8 bits, agregar ceros a la izquierda
            while (binario.length() < 8) {
                binario = "0" + binario;
            }
        }

        return binario;
    }

    public static String complementoA1(String binario) {
        char[] bits = binario.toCharArray();

        // Invertir todos los bits sin cambiar el bit más significativo
        for (int i = 0; i < bits.length; i++) {
            if (bits[i] == '0') {
                bits[i] = '1';
            } else {
                bits[i] = '0';
            }
        }

        return String.valueOf(bits);
    }
    public static void transcribir(File archivoS19, String s0, String s1, String s5, String s9) throws IOException {
        try (RandomAccessFile rndA = new RandomAccessFile(archivoS19.getName(), "rw")) {
            // Escribir el registro S0
            rndA.writeBytes(s0);
    
            // Escribir el registro S1
            rndA.writeBytes(s1);
    
            // Escribir el registro S5
            rndA.writeBytes(s5);
    
            // Posicionar el puntero al final del archivo
            rndA.seek(archivoS19.length());
    
            // Escribir el registro S9
            rndA.writeBytes(s9);
        }
    }
    public static String darforma(String numero) {
        StringBuilder resultado = new StringBuilder();

        // Iterar sobre cada par de caracteres en el número y agregar un espacio después de cada par
        for (int i = 0; i < numero.length(); i += 2) {
            resultado.append(numero.substring(i, i + 2));
            if (i + 2 < numero.length()) {
                resultado.append(" ");
            }
        }

        return resultado.toString();
    }
}
