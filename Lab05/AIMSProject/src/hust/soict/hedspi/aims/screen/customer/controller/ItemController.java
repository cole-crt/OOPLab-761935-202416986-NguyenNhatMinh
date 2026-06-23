package hust.soict.hedspi.aims.screen.customer.controller;

import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.exception.PlayerException;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.Disc;
import hust.soict.hedspi.aims.media.Playable;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ItemController {

    private Media media;
    private Cart cart;

    @FXML
    private Label lblTitle;

    @FXML
    private Label lblCost;

    @FXML
    private Button btnAddToCart;

    @FXML
    private Button btnPlay;

    public void setData(Media media, Cart cart) {
        this.media = media;
        this.cart = cart;
        lblTitle.setText(media.getTitle());
        lblCost.setText(media.getCost() + " $");

        if (media instanceof Playable) {
            btnPlay.setVisible(true);
        } else {
            btnPlay.setVisible(false); 
        }
    }

    @FXML
    void btnAddToCartClicked(ActionEvent event) {
        if (cart != null && media != null) {
            // Kiem tra san pham loi (Thoi luong <= 0 doi voi Disc)
            if (media instanceof Disc && ((Disc) media).getLength() <= 0) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Loi San Pham");
                alert.setHeaderText(null);
                alert.setContentText("San pham nay bi loi (thoi luong <= 0). Khong the them vao gio hang!");
                alert.showAndWait();
                return;
            }

            try {
                cart.addMedia(media);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Thanh cong");
                alert.setHeaderText(null);
                alert.setContentText("Da them " + media.getTitle() + " vao gio hang!");
                alert.showAndWait();
            } catch (IllegalArgumentException e) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Thong bao");
                alert.setHeaderText(null);
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
        }
    }

    @FXML
    void btnPlayClicked(ActionEvent event) {
        if (media instanceof Playable) {
            try {
                ((Playable) media).play();
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Dang phat");
                alert.setHeaderText(null);
                String info = "Dang phat: " + media.getTitle();
                if (media instanceof DigitalVideoDisc) {
                    info += "\nThoi luong: " + ((DigitalVideoDisc) media).getLength() + " phut";
                } else if (media instanceof CompactDisc) {
                    info += "\nThoi luong: " + ((CompactDisc) media).getLength() + " phut";
                }
                alert.setContentText(info);
                alert.showAndWait();
            } catch (PlayerException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Loi phat");
                alert.setHeaderText(null);
                alert.setContentText(e.getMessage());
                alert.showAndWait();
                e.printStackTrace();
            }
        }
    }
}