
package quiz1;

import javax.swing.JOptionPane;


public class QUIZ1 {

    
    public static void main(String[] args) {
        
        
        String nombre = "";
        String apellido = "";
        nombre=JOptionPane.showInputDialog("Digite su nombre");
        apellido=JOptionPane.showInputDialog("Digite su apellido");
       
        String lectura;
        double sal;
        
        
        lectura=JOptionPane.showInputDialog("Digite su salario");
        sal = Integer.parseInt(lectura);
        
        if (sal>=922000){
            double salariod;
            double salariof;
            salariod = sal / 10;
            salariof = sal-salariod;
            JOptionPane.showMessageDialog(null,"Su salario con impuesto de 10% es"+ salariof);
            
        if (sal>1352000){
            double salariod15;
            double salariof15;
            
            salariod15 = sal / 15;
            salariof15 = sal - salariod15;
            JOptionPane.showMessageDialog(null, "Su salario con el impuesto de 15% es de"+ salariof15);
                    
        }          
            
        }
        
        
        
        
        
        
        
        
    }
    
 }
