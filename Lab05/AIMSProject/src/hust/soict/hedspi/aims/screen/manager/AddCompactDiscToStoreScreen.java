package hust.soict.hedspi.aims.screen.manager;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.store.Store;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfTitle, tfCategory, tfArtist, tfDirector, tfCost;

    public AddCompactDiscToStoreScreen(Store store) {
        super(store);
        setTitle("Them CD vao cua hang");
        setVisible(true);
    }

    @Override
    protected JPanel createCenter() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));

        panel.add(new JLabel("Tieu de: "));
        tfTitle = new JTextField();
        panel.add(tfTitle);

        panel.add(new JLabel("The loai: "));
        tfCategory = new JTextField();
        panel.add(tfCategory);

        panel.add(new JLabel("Nghe si: "));
        tfArtist = new JTextField();
        panel.add(tfArtist);

        panel.add(new JLabel("Dao dien: "));
        tfDirector = new JTextField();
        panel.add(tfDirector);

        panel.add(new JLabel("Gia ($): "));
        tfCost = new JTextField();
        panel.add(tfCost);

        JButton btnAdd = new JButton("Them san pham");
        btnAdd.addActionListener(e -> {
            String title = tfTitle.getText();
            String category = tfCategory.getText();
            String artist = tfArtist.getText();
            String director = tfDirector.getText();
            float cost = Float.parseFloat(tfCost.getText());

            CompactDisc cd = new CompactDisc(title, category, artist, director, cost);
            store.addMedia(cd);

            JOptionPane.showMessageDialog(this, "Da them CD thanh cong!");
            new StoreManagerScreen(store);
            this.dispose();
        });
        panel.add(btnAdd);

        return panel;
    }
}