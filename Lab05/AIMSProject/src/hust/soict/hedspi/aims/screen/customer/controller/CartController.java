package hust.soict.hedspi.aims.screen.customer.controller;

import java.io.IOException;
import hust.soict.hedspi.aims.cart.Cart;
import hust.soict.hedspi.aims.exception.PlayerException;
import hust.soict.hedspi.aims.media.Media;
import hust.soict.hedspi.aims.media.Playable;
import hust.soict.hedspi.aims.media.DigitalVideoDisc;
import hust.soict.hedspi.aims.media.CompactDisc;
import hust.soict.hedspi.aims.store.Store;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Alert;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.transformation.FilteredList;
import javafx.stage.Stage;

public class CartController {

    @FXML
    private TableView<Media> tvMedia;

    @FXML
    private TableColumn<Media, Integer> colMediaId;

    @FXML
    private TableColumn<Media, String> colMediaTitle;

    @FXML
    private TableColumn<Media, String> colMediaCategory;

    @FXML
    private TableColumn<Media, Float> colMediaCost;

    @FXML
    private ToggleGroup filterCategory;

    @FXML
    private TextField tfFilter;

    @FXML
    private Button btnPlay;

    @FXML
    private Button btnRemove;

    @FXML
    private Label lblTotalCost;

    private Cart cart;
    private Store store;

    public CartController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }

    @FXML
    public void initialize() {
        colMediaId.setCellValueFactory(new PropertyValueFactory<Media, Integer>("id"));
        colMediaTitle.setCellValueFactory(new PropertyValueFactory<Media, String>("title"));
        colMediaCategory.setCellValueFactory(new PropertyValueFactory<Media, String>("category"));
        colMediaCost.setCellValueFactory(new PropertyValueFactory<Media, Float>("cost"));

        if (cart != null) {
            FilteredList<Media> filteredData = new FilteredList<>(cart.getItemsInCart(), p -> true);
            tvMedia.setItems(filteredData);
            
            updateTotalCost();
            
            cart.getItemsInCart().addListener((javafx.collections.ListChangeListener.Change<? extends Media> c) -> {
                updateTotalCost();
            });

            tfFilter.textProperty().addListener((observable, oldValue, newValue) -> {
                filteredData.setPredicate(media -> {
                    if (newValue == null || newValue.isEmpty()) return true;
                    String lowerCaseFilter = newValue.toLowerCase();
                    RadioButton selectedRadio = (RadioButton) filterCategory.getSelectedToggle();
                    if (selectedRadio != null && selectedRadio.getText().equals("By Title")) {
                        return media.getTitle().toLowerCase().contains(lowerCaseFilter);
                    } else {
                        return String.valueOf(media.getId()).contains(lowerCaseFilter);
                    }
                });
            });
        }

        btnPlay.setVisible(false);
        btnRemove.setVisible(false);

        tvMedia.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<Media>() {
            @Override
            public void changed(ObservableValue<? extends Media> observable, Media oldValue, Media newValue) {
                if (newValue != null) {
                    updateSelection(newValue);
                }
            }
        });
    }

    private void updateSelection(Media media) {
        btnRemove.setVisible(true);
        
        if (media instanceof Playable) {
            btnPlay.setVisible(true);
        } else {
            btnPlay.setVisible(false);
        }
    }

    private void updateTotalCost() {
        if (cart != null) {
            float total = cart.totalCost();
            lblTotalCost.setText(String.format("%.2f $", total));
        }
    }

    @FXML
    void btnRemovePressed(ActionEvent event) {
        Media media = tvMedia.getSelectionModel().getSelectedItem();
        if (media != null && cart != null) {
            try {
                cart.removeMedia(media); 
                updateTotalCost();       
                
                btnPlay.setVisible(false);
                btnRemove.setVisible(false);
            } catch (IllegalArgumentException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Loi");
                alert.setHeaderText(null);
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
        }
    }

    @FXML
    void btnPlayPressed(ActionEvent event) {
        Media media = tvMedia.getSelectionModel().getSelectedItem();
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

    @FXML
    void btnPlaceOrderPressed(ActionEvent event) {
        if (cart != null && !cart.getItemsInCart().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Dat hang thanh cong");
            alert.setHeaderText(null);
            alert.setContentText("Dat hang thanh cong! Tong tien: " + lblTotalCost.getText());
            alert.showAndWait();
            cart.getItemsInCart().clear(); 
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Gio hang trong");
            alert.setHeaderText(null);
            alert.setContentText("Gio hang trong! Vui long them san pham.");
            alert.showAndWait();
        }
    }

    @FXML
    void btnViewStorePressed(ActionEvent event) {
        try {
            String storeScreenFXML = "/hust/soict/hedspi/aims/screen/customer/view/Store.fxml";
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(storeScreenFXML));
            fxmlLoader.setControllerFactory(c -> new ViewStoreController(store, cart));
            Parent root = fxmlLoader.load();
            ViewStoreController storeController = fxmlLoader.getController();
            storeController.setStore(store);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Cua hang");
            stage.show();
        } catch (IOException e) {
            System.err.println("Loi khi quay lai man hinh Cua hang:");
            e.printStackTrace();
        }
    }
}