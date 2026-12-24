/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package petcare;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import petcare.view.LoginForm;

public class PetCare {

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(PetCare.class.getName()).log(java.util.logging.Level.WARNING, null, ex);
        }

        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}
