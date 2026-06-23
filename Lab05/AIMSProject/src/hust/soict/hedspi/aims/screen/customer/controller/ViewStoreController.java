package hust.soict.hedspi.aims.screen.customer.controller;

import java.io.IOException;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.store.Store;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class ViewStoreController {
    @FXML
    private GridPane gridPane;          

    @FXML
    private Button btnViewCart;         

    private Store store;                
    private Cart cart;                  

    public ViewStoreController(Store store, Cart cart) {
        this.store = store;
        this.cart = (cart != null) ? cart : new Cart();
    }

    public ViewStoreController(Store store) {
        this(store, new Cart());
    }
    
    public ViewStoreController() {
        this.cart = new Cart();
    }

    @FXML
    public void initialize() {
    }
    
    @FXML
    void btnViewCartPressed(ActionEvent event) {
        try {
            String cartScreenFXML = "/hust/soict/hedspi/aims/screen/customer/view/Cart.fxml";
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(cartScreenFXML));
            fxmlLoader.setControllerFactory(c -> new CartController(store, cart));
            Parent root = fxmlLoader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Gio hang");
            stage.show();
        } catch (IOException e) {
            System.err.println("Loi chuyen man hinh Gio hang:");
            e.printStackTrace();
        }
    }

    public void setStore(Store store) {
        this.store = store;
        gridPane.getChildren().clear();

        int column = 0;
        int row = 1;
        try {
            for (Media media : store.getItemsInStore()) {
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/hust/soict/hedspi/aims/screen/customer/view/Item.fxml"));
                AnchorPane itemNode = fxmlLoader.load();

                ItemController itemController = fxmlLoader.getController();
                itemController.setData(media, cart);

                if (column == 3) {   
                    column = 0;
                    row++;
                }
                gridPane.add(itemNode, column++, row);
                GridPane.setMargin(itemNode, new Insets(10));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}