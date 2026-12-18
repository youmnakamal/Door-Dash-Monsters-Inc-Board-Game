package game.gui.controller;
import java.io.IOException;
import javafx.scene.Scene;
import game.engine.Game;
import game.engine.Role;
import game.gui.app.GameApp;
import game.gui.view.StartView;
import game.gui.view.Theme;
import game.gui.controller.GameController;

public class StartController {
 private final StartView view = new StartView();
 public StartController() {
 view.getInstructionsButton().setOnAction(e -> showInstructions());
 view.getStartButton().setOnAction(e -> startGame());
 }
 public Scene buildScene() {
 return new Scene(view.getRoot(), Theme.WINDOW_W, Theme.WINDOW_H);
 }
 private void showInstructions() {
	    javafx.scene.control.TextArea ta = new javafx.scene.control.TextArea(
	        "Goal: be the first monster to land on cell 99 with at least 1000 energy.\n\n" +
	        "Each turn you can: optionally activate your monster's powerup (costs 500 energy), " +
	        "then roll the dice and move forward.\n\n" +
	        "Cells:\n" +
	        "- Doors: gain energy if role matches, lose if not.\n" +
	        "- Monster cells: same role grants free powerup.\n" +
	        "- Card cells: draw a random card.\n" +
	        "- Conveyor belts: jump forward.\n" +
	        "- Contamination socks: jump backward, lose 100 energy.\n\n" +
	        "Pick SCARER or LAUGHER and click Start!");
	    ta.setEditable(false);
	    ta.setWrapText(true);
	    javafx.scene.Scene scene = new javafx.scene.Scene(new javafx.scene.layout.StackPane(ta), 400, 300);
	    javafx.stage.Stage popup = new javafx.stage.Stage();
	    popup.setTitle("📖 Game Instructions");
	    popup.setScene(scene);
	    popup.show();
	}
 private void startGame() {
	 Role role = view.getSelectedRole();
	 if (role == null) return; 
	 try {
	 Game game = new Game(role);
	 GameController gameController = new GameController(game);
	 GameApp.setScene(gameController.buildScene());
	 } catch (IOException ex) {
		 System.out.println("Error: " + ex.getMessage());
	 }
	 }
	}
