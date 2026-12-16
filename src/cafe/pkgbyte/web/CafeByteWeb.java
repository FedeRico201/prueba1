package cafe.pkgbyte.web;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

/**
 *
 * @author Fede
 */
public class CafeByteWeb {
    
    /*
     * @throws java.io.IOException
     */
    
    public static void main(String[] args)throws IOException {
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));

        int cafe;
        
        System.out.println("Cuantos cafes queres?");
        cafe = Integer.parseInt(teclado.readLine());
        
        System.out.println("Tomaras " + cafe + " cafe(s)?");
        
        
        
    }
    
    
}
