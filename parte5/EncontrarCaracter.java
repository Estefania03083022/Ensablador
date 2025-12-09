package parte5;

public class EncontrarCaracter 
{
    public static boolean encontarComa(String cadena)
    {
        boolean coma = false;
        for (int i = 0; i < cadena.length(); i++) 
        {
            if (cadena.charAt(i) == ',') 
            {
                coma = true;
            }
        }
        return coma;
    } 
    /**
     * Devuelve el valor Hexadecimal de un caracter
     * (En el programa es utilizado para convertir en hexadecimal una cadena de caracteres para el TABOP)
     * @param caracter Ingresa el caracter a analizar y devolver su valor ASCII
     * @return Valor hexadecimal del caracter ingresado. Ejemplo: "A" -> 41
     */
    public static String retornarASCII(char caracter)
    {
        int vslorASCII = (int) caracter;
        String valorHex = Integer.toHexString(vslorASCII).toUpperCase();
        if (valorHex.length() < 2)
            valorHex = "0" + valorHex + " ";
        else valorHex = valorHex + " ";  
        return valorHex;
    }
    /**
     * 
     * @param operando Ingresa el operando a analizar, este operando NO debe tener comillas
     * @return true o false si la cadena de caracteres está dentro de la tabla ASCII
     */
    public static boolean sonCar(String operando)
    {
        boolean sonCaracter = false;
        for (int i = 0; i < operando.length(); i++)
        {
            int caracter = (int) operando.charAt(i);
            if(caracter >= 0 && caracter <= 255)
               sonCaracter = true;
            else{sonCaracter = false;break;}
        }
        return sonCaracter;
    }
  
}
