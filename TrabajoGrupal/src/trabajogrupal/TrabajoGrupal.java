package trabajogrupal;

import java.util.Stack;
import javax.swing.JOptionPane;

/*
 * @author Javid Salazar
 * @author Miguel Montes
 * @author Lucas Ruda
 */

public class TrabajoGrupal {
    
    public static int evaluarPostfija(String expresion) {
        Stack<Integer> pila = new Stack<>();
        
        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);
            
            if (Character.isDigit(c)) {
                pila.push(c - '0');
            } 
            
            else {
                int sig = pila.pop();
                int cab = pila.pop();

                switch (c) {
                    case '+':
                        pila.push(cab + sig);
                        break;
                    case '-':
                        pila.push(cab - sig);
                        break;
                    case '*':
                        pila.push(cab * sig);
                        break;
                    case '/':
                        pila.push(cab / sig);
                        break;
                }
            }
        }
        return pila.pop();
    }
    
    public static void main(String[] args) {
        
        String expre = JOptionPane.showInputDialog(null,"Ingresa una expresión posfija");
        
        int resultado = evaluarPostfija(expre);
        JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
    }
}