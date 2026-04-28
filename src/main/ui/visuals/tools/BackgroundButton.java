package ui.visuals.tools;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;

import ui.visuals.HomePage;

// button to change background
public class BackgroundButton extends Button {
    private int current;
    private List<ImageIcon> imagelist;
    private JButton bgButton;
    private JLabel imageLabel;

    // shares pages with button
    public BackgroundButton(HomePage home, JLabel imageLabel) {
        super(home);
        this.imageLabel = imageLabel;
        this.current = home.getCurrentIndex();
    }

    // MODIFIES: this
    // EFFECTS: formats and puts images into list 
    public void imgLister() {
        URL url = getClass().getResource("/image/library.jpeg");
        URL url2 = getClass().getResource("/image/library2.jpeg");
        URL url3 = getClass().getResource("/image/library3.jpg");
        URL url4 = getClass().getResource("/image/library4.jpg");
        URL url5 = getClass().getResource("/image/library5.jpg");
        URL url6 = getClass().getResource("/image/library6.jpg");
        List<URL> bglist = new ArrayList<>(List.of(url, url2, url3, url4, url5, url6));

        imagelist = new ArrayList<>();
        for (URL u : bglist) {
            ImageIcon image = new ImageIcon(u);
            Image resize = image.getImage().getScaledInstance(400, 400, Image.SCALE_SMOOTH);
            imagelist.add(new ImageIcon(resize));
        }
    }

    public List<ImageIcon> getImageList() {
        return imagelist;
    }
    
    // MODIFIES: home
    // EFFECTS: draws and creates button
    public JButton create() {
        bgButton = super.make(" BACKGROUND ", Color.MAGENTA);

        imgLister();

        if (!imagelist.isEmpty()) {
            imageLabel.setIcon(imagelist.get(current));
        }

        bgButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                current = (current + 1);
                if (current < 6) {
                    imageLabel.setIcon(imagelist.get(current));
                } else if (current == 6) {
                    current = 0;
                    imageLabel.setIcon(imagelist.get(current));
                }
            }
        });

        return bgButton;
    }
}
