package game.gui.view;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.util.Duration;
import javafx.animation.ScaleTransition;

public class ControlsBar {
    private final HBox root = new HBox(20);
    private final Button powerupBtn = new Button("⏫ Use Powerup (500)");
    private final Button rollBtn = new Button("🎲 Roll dice");
    private final DicePanel dice = new DicePanel();
    private final Label turnLabel = new Label("Current turn: -");

    public ControlsBar() {
        root.setAlignment(Pos.CENTER_LEFT);
        root.setStyle("-fx-background-color: #161b22; -fx-padding: 10; -fx-border-color: " +
                Theme.UI_PRIMARY + "; -fx-border-width: 0 0 2 0;");
        powerupBtn.setStyle(
        	    "-fx-font-size: 16px;" +
        	    "-fx-padding: 10 24;" +
        	    "-fx-background-color: linear-gradient(#8b5cf6, #6d28d9);" +
        	    "-fx-text-fill: white;" +
        	    "-fx-background-radius: 12;" +
        	    "-fx-font-weight: bold;" +
        	    "-fx-cursor: hand;"
        	);

        	rollBtn.setStyle(
        	    "-fx-font-size: 18px;" +
        	    "-fx-padding: 10 22;" +
        	    "-fx-background-color: linear-gradient(#06b6d4, #2563eb);" +
        	    "-fx-text-fill: white;" +
        	    "-fx-background-radius: 12;" +
        	    "-fx-font-weight: bold;" +
        	    "-fx-cursor: hand;"
        	);
        	powerupBtn.setOnMouseEntered(e -> {
        	    powerupBtn.setScaleX(1.05);
        	    powerupBtn.setScaleY(1.05);
        	});

        	powerupBtn.setOnMouseExited(e -> {
        	    powerupBtn.setScaleX(1);
        	    powerupBtn.setScaleY(1);
        	});
        	powerupBtn.setOnMousePressed(e -> {

        	    ScaleTransition click = new ScaleTransition(Duration.millis(90), powerupBtn);

        	    click.setToX(0.9);
        	    click.setToY(0.9);

        	    click.setAutoReverse(true);
        	    click.setCycleCount(2);

        	    click.play();
        	});

        	rollBtn.setOnMouseEntered(e -> {
        	    rollBtn.setScaleX(1.05);
        	    rollBtn.setScaleY(1.05);
        	});

        	rollBtn.setOnMouseExited(e -> {
        	    rollBtn.setScaleX(1);
        	    rollBtn.setScaleY(1);
        	});
        	rollBtn.setOnMousePressed(e -> {

        	    ScaleTransition click = new ScaleTransition(Duration.millis(100), rollBtn);

        	    click.setToX(0.9);
        	    click.setToY(0.9);

        	    click.setAutoReverse(true);
        	    click.setCycleCount(2);

        	    click.play();
        	});
        turnLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: " +
                Theme.UI_PRIMARY + ";");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        root.getChildren().addAll(powerupBtn, rollBtn, dice.getRoot(), spacer, turnLabel);
    }

    public Button getPowerupBtn() { return powerupBtn; }
    public Button getRollBtn() { return rollBtn; }
    public DicePanel getDice() { return dice; }
    public Label getTurnLabel() { return turnLabel; }
    public HBox getRoot() { return root; }
}
