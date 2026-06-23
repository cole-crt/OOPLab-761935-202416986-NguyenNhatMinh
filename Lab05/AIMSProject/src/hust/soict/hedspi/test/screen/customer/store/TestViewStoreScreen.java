package hust.soict.hedspi.test.screen.customer.store;

import hust.soict.hedspi.aims.media.Book;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.Track;
import hust.soict.hedspi.aims.screen.customer.controller.ViewStoreController;
import hust.soict.hedspi.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestViewStoreScreen extends Application {
    private static Store store;

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("/hust/soict/hedspi/aims/screen/customer/view/Store.fxml"));
        Parent root = loader.load();

        ViewStoreController viewStoreController = loader.getController();
        viewStoreController.setStore(store);

        primaryStage.setTitle("Cua hang AIMS");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        store = new Store();
        
        store.addMedia(new DigitalVideoDisc("Star Wars", "Sci-Fi", "George Lucas", 124, 24.95f));
        store.addMedia(new DigitalVideoDisc("Aladdin", "Animation", "John Musker", 90, 18.99f));
        store.addMedia(new DigitalVideoDisc("The Matrix", "Action", "Wachowskis", 136, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars 2", "Sci-Fi", "George Lucas", 124, 24.95f));
        store.addMedia(new DigitalVideoDisc("Aladdin 2", "Animation", "John Musker", 90, 18.99f));
        store.addMedia(new DigitalVideoDisc("The Matrix 2", "Action", "Wachowskis", 136, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars 3", "Sci-Fi", "George Lucas", 124, 24.95f));
        store.addMedia(new DigitalVideoDisc("Aladdin 3", "Animation", "John Musker", 90, 18.99f));
        store.addMedia(new DigitalVideoDisc("The Matrix 3", "Action", "Wachowskis", 136, 19.95f));
        store.addMedia(new DigitalVideoDisc("Loi - DVD Khong thoi luong", "Error", "Unknown", 0, 10.00f));

        CompactDisc cd1 = new CompactDisc("Future Nostalgia", "Pop", "Dua Lipa", "Warner Records", 15.0f);
        cd1.addTrack(new Track("Don't Start Now", 3));
        cd1.addTrack(new Track("Levitating", 4));
        store.addMedia(cd1);

        CompactDisc cd2 = new CompactDisc("Divide", "Pop", "Ed Sheeran", "Asylum", 12.5f);
        cd2.addTrack(new Track("Shape of You", 4));
        store.addMedia(cd2);


        Book book1 = new Book(1, "Java Programming", "Technology", 45.50f);
        book1.addAuthor("James Gosling"); 
        store.addMedia(book1);

        Book book2 = new Book(2, "Design Patterns", "Computer Science", 55.00f);
        book2.addAuthor("Erich Gamma");
        book2.addAuthor("Richard Helm");
        store.addMedia(book2);
        System.out.println("\n--- BAT DAU TEST EXCEPTION ---");
        
        try {
            System.out.println("Test 1: Tao sach voi gia tien am...");
            Book errorBook = new Book(3, "Error Book", "Misc", -15.0f);
        } catch (IllegalArgumentException e) {
            System.out.println("=> Da bat loi thanh cong: " + e.getMessage());
        }

        try {
            System.out.println("\nTest 2: Them trung tac gia vao Book...");
            book2.addAuthor("Erich Gamma"); 
        } catch (IllegalArgumentException e) {
            System.out.println("=> Da bat loi thanh cong: " + e.getMessage());
        }

        try {
            System.out.println("\nTest 3: Them san pham da co san vao Store...");
            store.addMedia(book1); 
        } catch (IllegalArgumentException e) {
            System.out.println("=> Da bat loi thanh cong: " + e.getMessage());
        }
        
        System.out.println("--- KET THUC TEST EXCEPTION ---\n");

        launch(args);
    }
}