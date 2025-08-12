package gui;

import javax.swing.SwingUtilities;
import com.formdev.flatlaf.FlatLightLaf; // <<< Importa o FlatLaf

public class App {
    public static void main(String[] args) {
        try {

            FlatLightLaf.setup();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Inicializa e exibe a tela de Login
                // new LoginFrame().setVisible(true);
                new LoginRegisterFrame().setVisible(true);
                ;
            }
        });
    }
}
