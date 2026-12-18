package game.gui.view;
import javafx.geometry.Insets;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import game.engine.monsters.Monster;
import javafx.animation.Animation;
import javafx.animation.ScaleTransition;
import javafx.util.Duration;
public class WinView {
 private final VBox root = new VBox(18);
 private final Button restartBtn = new Button("Back to start");
 public WinView(Monster winner, Monster player, Monster opponent) {
 Label title = new Label("GAME OVER");
 title.setEffect(
		    new javafx.scene.effect.DropShadow(
		        30,
		        javafx.scene.paint.Color.RED
		    )
		);
 title.setStyle("-fx-font-size: 56px; -fx-font-weight: bold; -fx-text-fill: " +
Theme.UI_ACCENT + ";");
 Label winnerLabel = new Label(winner.getName() + " wins for the " +
winner.getOriginalRole() + "s!");
 ScaleTransition pulse = new ScaleTransition(Duration.seconds(0.7), winnerLabel);

 pulse.setToX(1.15);
 pulse.setToY(1.15);

 pulse.setCycleCount(Animation.INDEFINITE);

 pulse.setAutoReverse(true);

 pulse.play();
 winnerLabel.setStyle("-fx-font-size: 28px; -fx-text-fill: " + Theme.UI_PRIMARY +
";");
 Label playerEnergy = new Label("Player - " + player.getName() + " final energy: "
+ player.getEnergy());
 Label opponentEnergy = new Label("Opponent - " + opponent.getName() + " final energy: " + opponent.getEnergy());
 playerEnergy.setStyle("-fx-font-size: 18px;");
 opponentEnergy.setStyle("-fx-font-size: 18px;");
 restartBtn.setStyle("-fx-font-size: 20px; -fx-padding: 10 28;" +
 " -fx-background-color: " + Theme.UI_PRIMARY + "; -fx-text-fill: white;" + " -fx-background-radius: 6;");
 root.setAlignment(Pos.CENTER);
 root.setPadding(new Insets(40));
 root.setStyle("-fx-background-color: " + Theme.UI_BG + ";");
 root.getChildren().addAll(title, winnerLabel, playerEnergy, opponentEnergy,
restartBtn);
 }
 public Button getRestartButton() { return restartBtn; }
 public VBox getRoot() { return root; }
}
