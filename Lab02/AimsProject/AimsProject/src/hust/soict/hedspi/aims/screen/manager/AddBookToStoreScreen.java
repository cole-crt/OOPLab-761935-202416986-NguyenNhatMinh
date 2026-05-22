package hust.soict.hedspi.aims.screen.manager;

import javax.swing.JFrame;

import hust.soict.hedspi.aims.store.Store;

public class AddBookToStoreScreen extends JFrame {

    private Store store;

    public AddBookToStoreScreen(Store store) {

        this.store = store;

        setTitle("Add Book");

        setSize(500, 400);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setVisible(true);
    }
}