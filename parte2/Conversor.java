package parte2;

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
        }else if(operando.startsWith("%"))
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
     * Para la conversion binario a decimal
     * Usaremos la libreria ya disponible en Java "Long"
     * Long.parseLong(Binario, 2);
     */

}
