import java.awt.*;
import java.awt.event.*;

class MenuItemAction extends Frame implements ActionListener {
    MenuBar mb;
    Menu m;
    MenuItem exit;

    public MenuItemAction() {
        createAndShowGUI();
    }

    private void createAndShowGUI() {
        setTitle("ActionListener for MenuItem");
        mb = new MenuBar();
        m = new Menu("Menu");
        exit = new MenuItem("Exit");
        exit.addActionListener(this);
        m.add(exit);
        mb.add(m);
        setMenuBar(mb);
        setSize(400, 400);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        System.exit(0);
    }

    public static void main(String args[]) {
        new MenuItemAction();
    }
}