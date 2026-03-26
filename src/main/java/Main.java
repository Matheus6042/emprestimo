
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        double S, P, E;
        S = Double.parseDouble(JOptionPane.showInputDialog("Digite o Salário Bruto: "));
        P = Double.parseDouble(JOptionPane.showInputDialog("Insira suas parcelas: "));
        E = S * 0.3;
        if (E <= P) {
            JOptionPane.showMessageDialog(null, "Empréstimo Concedido! ");
        } else {
            JOptionPane.showMessageDialog(null, "Empréstimo Negado! ");
        }
    }
}
