package hust.soict.hedspi.aims.screen.manager;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.store.Store;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfTitle, tfCategory, tfDirector, tfLength, tfCost;

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store);
        setTitle("Them DVD vao cua hang");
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

        panel.add(new JLabel("Dao dien: "));
        tfDirector = new JTextField();
        panel.add(tfDirector);

        panel.add(new JLabel("Thoi luong: "));
        tfLength = new JTextField();
        panel.add(tfLength);

        panel.add(new JLabel("Gia ($): "));
        tfCost = new JTextField();
        panel.add(tfCost);

        JButton btnAdd = new JButton("Them san pham");
        btnAdd.addActionListener(e -> {
            String title = tfTitle.getText();
            String category = tfCategory.getText();
            String director = tfDirector.getText();
            int length = Integer.parseInt(tfLength.getText());
            float cost = Float.parseFloat(tfCost.getText());

            DigitalVideoDisc dvd = new DigitalVideoDisc(title, category, director, length, cost);
            store.addMedia(dvd);

            JOptionPane.showMessageDialog(this, "Da them DVD thanh cong!");
            new StoreManagerScreen(store);
            this.dispose();
        });
        panel.add(btnAdd);

        return panel;
    }
}