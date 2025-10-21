package Kakost;

import service.DatabaseInitializer;
import View.FrmLogin;

/**
 *
 * @author USER
 */
public class Kakost {

    public static void main(String[] args) {

        DatabaseInitializer.initialize(); 

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmLogin().setVisible(true);
            }
        });
    }
    
}