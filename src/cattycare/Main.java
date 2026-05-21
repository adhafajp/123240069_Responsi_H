/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cattycare;

import cattycare.controller.CattyCareController;
import cattycare.view.CattyCareView;
import cattycare.model.PenitipanDAO;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CattyCareView view = new CattyCareView();
            PenitipanDAO dao = new PenitipanDAO();
            new CattyCareController(view, dao);
            view.setVisible(true);
        });
    }
}
