

package game.gui.view;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import game.engine.Role;

public class StartView {
 private final VBox root = new VBox(20);
 private final ToggleButton scarerBtn = new ToggleButton("👹 SCARER");
 private final ToggleButton laugherBtn = new ToggleButton("😂 LAUGHER");
 private final Button instructionsBtn = new Button("📖 Game instructions");
 private final Button startBtn = new Button("▶ Start game");
 private final ToggleGroup sideGroup = new ToggleGroup();
 private final Label statusLabel = new Label("Pick a side to enable Start.");
 public StartView() {
 Label title = new Label("DooR DasH");
 title.setStyle("-fx-font-size: 54px; -fx-font-weight: normal; -fx-text-fill: #00e5ff; -fx-effect: dropshadow(gaussian, #00e5ff, 8, 0.2, 0, 0);");
 Label subtitle = new Label("Scare vs Laugh Touchdown");
 subtitle.setStyle("-fx-font-size: 24px; -fx-font-style: italic; -fx-text-fill: #b0bec5;");
scarerBtn.setToggleGroup(sideGroup);
laugherBtn.setToggleGroup(sideGroup);
styleToggle(scarerBtn);
styleToggle(laugherBtn);
HBox sideRow = new HBox(20, scarerBtn, laugherBtn);
sideRow.setAlignment(Pos.CENTER);
startBtn.setStyle(
"-fx-font-size: 22px; -fx-padding: 12 32; " +
"-fx-background-color: " + Theme.UI_ACCENT + "; -fx-text-fill: white; " +
"-fx-background-radius: 6;");
startBtn.setDisable(true);
instructionsBtn.setStyle("-fx-font-size: 16px; -fx-padding: 8 18;");
statusLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #8b949e;");

sideGroup.selectedToggleProperty().addListener((obs, oldT, newT) -> {
startBtn.setDisable(newT == null);
statusLabel.setText(newT == null ? "Pick a side to enable Start." : "Side selected. You can start now.");
});
VBox buttons = new VBox(12, startBtn, instructionsBtn, statusLabel);
buttons.setAlignment(Pos.CENTER);
root.setAlignment(Pos.CENTER);
root.setPadding(new Insets(40));
root.setStyle("-fx-background-color: " + Theme.UI_BG + ";");
root.getChildren().addAll(title, subtitle, sideRow, buttons);
}
private void styleToggle(ToggleButton b) {
b.setStyle("-fx-font-size: 20px; -fx-padding: 14 28; -fx-background-radius: 8;");
b.setMinWidth(180);
}

public Role getSelectedRole() {
if (scarerBtn.isSelected()) return Role.SCARER;
if (laugherBtn.isSelected()) return Role.LAUGHER;
return null;
}
public Button getStartButton() { return startBtn; }
public Button getInstructionsButton() { return instructionsBtn; }
public VBox getRoot() { return root; }
}