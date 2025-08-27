import javax.swing.JOptionPane;
public class app1 {
    public static void main(String[] args){
        
    int num1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro número"));
    int num2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo número"));
        
    int soma = num1 + num2; // Declara e calcula soma
        
    JOptionPane.showMessageDialog(null, "O resultado da sua soma sera: " + soma);
    }
}
