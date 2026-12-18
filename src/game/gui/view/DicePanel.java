package game.gui.view;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
public class DicePanel {
 private final StackPane root = new StackPane();
 private final Label valueLabel = new Label("-");
 public DicePanel() {
 root.setPrefSize(72, 72);
 root.setStyle("-fx-background-color: white; -fx-border-color: #1F3864;" +
 " -fx-border-width: 3; -fx-border-radius: 12; -fx-background-radius:12;");
 valueLabel.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill:#1F3864;");
 StackPane.setAlignment(valueLabel, Pos.CENTER);
 root.getChildren().add(valueLabel);
 }
 public void setValue(int v) { valueLabel.setText(String.valueOf(v)); }
 public void clear() { valueLabel.setText("-"); }
 public StackPane getRoot() { return root; }
}
