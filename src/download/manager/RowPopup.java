package download.manager;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JTable;

public class RowPopup extends JPopupMenu {
    
    public RowPopup(JTable table, ActionListener startActionListener) {
        JMenuItem start = new JMenuItem("Start Download");
        start.addActionListener(startActionListener);
        add(start);
    }
}
