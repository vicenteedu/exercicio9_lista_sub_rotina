
import javax.swing.JOptionPane;

public class Principal {

    public static void main(String[] args) {

        double num1, num2;

        num1 = Double.parseDouble(
                JOptionPane.showInputDialog("Digite o primeiro número:")
        );

        num2 = Double.parseDouble(
                JOptionPane.showInputDialog("Digite o segundo número:")
        );
        
        ordenar(num1, num2);

    }
    static void ordenar(double a, double b) {

        double aux;
        
        if (a > b) {
            aux = a;
            a = b;
            b = aux;
        }

        JOptionPane.showMessageDialog(
                null,
                "Números em ordem crescente:\n"
                + a + "\n"
                + b
        );
    }
}
