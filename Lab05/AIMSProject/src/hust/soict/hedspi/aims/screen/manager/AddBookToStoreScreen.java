package hust.soict.hedspi.aims.screen.manager;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.store.Store;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfId, tfTitle, tfCategory, tfCost, tfAuthor;

    public AddBookToStoreScreen(Store store) {
        super(store);
        setTitle("Them sach vao cua hang");
        setVisible(true);
    }

    @Override
    protected JPanel createCenter() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));

        panel.add(new JLabel("ID: "));
        tfId = new JTextField();
        panel.add(tfId);

        panel.add(new JLabel("Tieu de: "));
        tfTitle = new JTextField();
        panel.add(tfTitle);

        panel.add(new JLabel("The loai: "));
        tfCategory = new JTextField();
        panel.add(tfCategory);

        panel.add(new JLabel("Gia ($): "));
        tfCost = new JTextField();
        panel.add(tfCost);

        panel.add(new JLabel("Tac gia: "));
        tfAuthor = new JTextField();
        panel.add(tfAuthor);

        JButton btnAdd = new JButton("Them san pham");
        btnAdd.addActionListener(e -> {
            try {
                int id = Integer.parseInt(tfId.getText());
                String title = tfTitle.getText();
                String category = tfCategory.getText();
                float cost = Float.parseFloat(tfCost.getText());

                Book book = new Book(id, title, category, cost);
                
                String author = tfAuthor.getText().trim();
                if (!author.isEmpty()) {
                    book.addAuthor(author);
                }

                store.addMedia(book);
                JOptionPane.showMessageDialog(this, "Da them sach thanh cong!");
                new StoreManagerScreen(store);
                this.dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Dinh dang so khong hop le cho ID hoac Gia!", "Loi nhap lieu", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Loi nhap lieu", JOptionPane.ERROR_MESSAGE);
            }
        });
        panel.add(btnAdd);

        return panel;
    }
}