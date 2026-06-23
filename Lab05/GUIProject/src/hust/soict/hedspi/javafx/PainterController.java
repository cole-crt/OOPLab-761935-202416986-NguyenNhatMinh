package hust.soict.hedspi.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class PainterController {

    @FXML
    private Pane drawingAreaPane;

    @FXML
    private RadioButton penRadioButton; 

    @FXML
    private RadioButton eraserRadioButton; 

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
        double x = event.getX();
        double y = event.getY();

        // Chỉ vẽ khi tọa độ chuột nằm trong phạm vi giới hạn của drawingAreaPane
        if (x >= 0 && x <= drawingAreaPane.getWidth() && 
            y >= 0 && y <= drawingAreaPane.getHeight()) {
            
            Color color = Color.BLACK;
            if (eraserRadioButton.isSelected()) {
                color = Color.WHITE; 
            }
            
            Circle newCircle = new Circle(x, y, 4, color);
            drawingAreaPane.getChildren().add(newCircle);
        }
    }

    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }
}