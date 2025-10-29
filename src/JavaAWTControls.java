
package javawt;

import java.awt.*;
import java.awt.event.*;

public class JavaAWTControls {

    JavaAWTControls() {
        // Frame
        Frame f = new Frame("Java AWT UI Elements");
        f.setSize(400, 300);
        f.setLayout(null);

        // Labels
        Label l = new Label("JAVA AWT UI ELEMENTS");
        Label l2 = new Label();

        l.setBounds(100, 50, 200, 30);
        l2.setBounds(50, 200, 300, 30);

        // Buttons
        Button b = new Button("Click Me");
        Button bfile = new Button("Open File");

        b.setBounds(50, 100, 80, 30);
        bfile.setBounds(150, 100, 80, 30);

        // FileDialog
        final FileDialog fileDialog = new FileDialog(f, "Select File");

        bfile.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fileDialog.setVisible(true);
                String file = fileDialog.getFile();
                String dir = fileDialog.getDirectory();
                if (file != null && dir != null) {
                    l2.setText("File Selected: " + dir + file);
                } else {
                    l2.setText("No file selected");
                }
            }
        });

        b.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                l2.setText("Button Clicked!");
            }
        });

        // Add components to frame
        f.add(l);
        f.add(l2);
        f.add(b);
        f.add(bfile);

        // Window closing
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });

        f.setVisible(true);
    }

    public static void main(String[] args) {
        new JavaAWTControls();
    }
}
