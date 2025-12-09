package parte3;

public class EncontarCaracter 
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
  
}
