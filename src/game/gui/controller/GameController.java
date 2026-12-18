package game.gui.controller;
import javafx.scene.Scene;
import game.gui.controller.WinController;
import game.engine.Constants;
import game.engine.Game;
import game.engine.cells.Cell;
import game.engine.exceptions.InvalidMoveException;
import game.engine.exceptions.OutOfEnergyException;
import game.engine.monsters.Monster;
import game.gui.app.GameApp;
import game.gui.view.GameView;
import game.gui.view.MonsterPanelView;
import game.gui.view.Theme;
import game.engine.Board;
import game.gui.view.LogPanel;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import javafx.animation.TranslateTransition;

public class GameController {
 private final Game game;
 private final GameView view = new GameView();
 private final MonsterPanelView playerPanel;
 private final MonsterPanelView opponentPanel;
 private final LogPanel logPanel = new LogPanel();
 private game.engine.cards.Card lastShownCard = null;
 private final AudioClip rollSound =
		    new AudioClip(getClass().getResource("/roll.wav").toExternalForm());

private final AudioClip powerupSound =
		    new AudioClip(getClass().getResource("/powerup.wav").toExternalForm());
private MediaPlayer bgMusic;

 public GameController(Game game) {
 this.game = game;
 Media bg = new Media(getClass().getResource("/monsters_inc_theme.mp3").toExternalForm());
 bgMusic = new MediaPlayer(bg);
 bgMusic.setCycleCount(MediaPlayer.INDEFINITE);
 bgMusic.setVolume(0.3);
 bgMusic.play();
 this.playerPanel = new MonsterPanelView(game.getPlayer(), true);
 this.opponentPanel = new MonsterPanelView(game.getOpponent(), false);
 view.getLeftColumn().getChildren().add(playerPanel.getRoot());
 view.getRightColumn().getChildren().addAll(opponentPanel.getRoot(), logPanel.getRoot());
 view.getBoardView().renderBoard(game.getBoard().getBoardCells());
 view.getBoardView().snapPlayerPosition(game.getPlayer().getPosition());
 view.getBoardView().snapOpponentPosition(game.getOpponent().getPosition());
 wireButtons();
 refreshAll();
 }
 private void wireButtons() {
	    view.getControls().getRollBtn().setOnAction(e -> {
	        rollSound.play();
	        handleRoll();
	    });

	    view.getControls().getPowerupBtn().setOnAction(e -> {
	        powerupSound.play();
	        handlePowerup();
	    });
	}
 private void handleRoll() {
	 Snap before = snapshot();
	 Monster movingPlayer = game.getCurrent();
	 String mover = movingPlayer.getName();
	 try {
	 game.playTurn();
	 int roll = game.getLastRoll();

	 Timeline diceAnim = new Timeline(
	     new KeyFrame(Duration.millis(80), e -> {
	         int random = 1 + (int)(Math.random() * 6);
	         view.getControls().getDice().setValue(random);
	     })
	 );

	 diceAnim.setCycleCount(10);

	 diceAnim.setOnFinished(e -> {
	     view.getControls().getDice().setValue(roll);
	 });

	 diceAnim.play();
	 logPanel.log(mover + " rolled " + roll);
	 } catch (InvalidMoveException ex) {
	 logPanel.log(mover + " tried to land on opponent - invalid move.");
	 showError("❌ Invalid move", "Cannot land on the opponent's cell. Position unchanged.");
	 TranslateTransition shake = new TranslateTransition(
			    Duration.millis(50),
			    view.getRoot()
			);

			shake.setByX(10);

			shake.setCycleCount(6);

			shake.setAutoReverse(true);

			shake.play();
	 }
	 Snap after = snapshot();
	 logEnergyDelta("Player", before.playerEnergy, after.playerEnergy,
	before.playerShielded, after.playerShielded);
	 logEnergyDelta("Opponent", before.opponentEnergy, after.opponentEnergy,
	before.opponentShielded, after.opponentShielded);
	 logPositionDelta("Player", before.playerPos, after.playerPos);
	 logPositionDelta("Opponent", before.opponentPos, after.opponentPos);
	 refreshAll();
	 int pos = movingPlayer.getPosition();

	 int row = pos / Constants.BOARD_COLS;

	 int col;

	 if (row % 2 != 0)
	     col = Constants.BOARD_COLS - 1 - (pos % Constants.BOARD_COLS);
	 else
	     col = pos % Constants.BOARD_COLS;

	 Cell landedCell = game.getBoard().getBoardCells()[row][col];

	 view.getBoardView().playLandingEffect(landedCell, pos);
	 refreshActivatedDoors();
	 detectAndShowCardDraw();
	 checkWin();
	}
 private void logEnergyDelta(String who, int before, int after, boolean shieldBefore, boolean
		 shieldAfter) {
		  if (before == after) {
		  if (shieldBefore && !shieldAfter) logPanel.log(who + "'s shield blocked an energy  loss.");
		  return;
		  }
		  int delta = after - before;
		  String sign = (delta > 0) ? "+" : "";
		  logPanel.log(who + " energy " + sign + delta + " (now " + after + ")");
		 }
		 private void logPositionDelta(String who, int before, int after) {
		  if (before != after) logPanel.log(who + " moved " + before + " -> " + after);
		 }
	private void handlePowerup() {
	 try {
	 game.usePowerup();
	 } catch (OutOfEnergyException ex) {
	 showError("Not enough energy",
	 "This monster needs at least 500 energy to activate a powerup.");
	 }
	 refreshAll();
	}
	private void refreshAll() {
	    playerPanel.refresh();
	    opponentPanel.refresh();
	    view.getBoardView().setPlayerPosition(game.getPlayer().getPosition());
	    view.getBoardView().setOpponentPosition(game.getOpponent().getPosition());
	    Monster cur = game.getCurrent();
	    view.getControls().getTurnLabel().setText("Current turn: " + cur.getName());
	}
 private void checkWin() {
	 Monster winner = game.getWinner();
	 if (winner != null) {
	 WinController win = new WinController(winner, game.getPlayer(), game.getOpponent());
	 GameApp.setScene(win.buildScene());
	 }
	}
	 
	 private void showInfo(String title, String body) {
		 javafx.stage.Stage dialog = new javafx.stage.Stage();
		    dialog.setTitle(title);
		    javafx.scene.control.Label label = new javafx.scene.control.Label(body);
		    label.setWrapText(true);
		    label.setStyle("-fx-padding: 20; -fx-font-size: 14px; -fx-text-fill: white;");
		    javafx.scene.layout.StackPane pane = new javafx.scene.layout.StackPane(label);
		    dialog.setScene(new javafx.scene.Scene(pane, 400, 150));
		    dialog.showAndWait();
	
	 }
	
	 private void detectAndShowCardDraw() {
		 game.engine.cards.Card current = Board.getLastDrawnCard();
		 if (current != null && current != lastShownCard) {
		 lastShownCard = current;
		 new game.gui.view.CardPopup(current).show();
		 }}
	 public Scene buildScene() {
		    Scene scene = new Scene(view.getRoot(), Theme.WINDOW_W, Theme.WINDOW_H);
		    scene.setOnKeyPressed(e -> {
		        if (e.getCode() == javafx.scene.input.KeyCode.W) {
		            game.getPlayer().setPosition(99);
		            game.getPlayer().setEnergy(1000);
		            refreshAll();
		            checkWin();
		        } else if (e.getCode() == javafx.scene.input.KeyCode.E) {
		            game.getCurrent().setEnergy(game.getCurrent().getEnergy() + 500);
		            refreshAll();
		        }
		    });
		    return scene;
		}
	 private void showError(String title, String message) {
		    javafx.stage.Stage dialog = new javafx.stage.Stage();
		    dialog.setTitle(title);

		    javafx.scene.control.Label label = new javafx.scene.control.Label(message);
		    label.setWrapText(true);
		    label.setStyle("-fx-font-size: 13px; -fx-text-fill: #C00000;");

		    javafx.scene.control.Button ok = new javafx.scene.control.Button("OK");
		    ok.setStyle("-fx-font-size: 13px; -fx-padding: 6 20;");
		    ok.setOnAction(e -> dialog.close());

		    javafx.scene.layout.VBox pane = new javafx.scene.layout.VBox(12, label, ok);
		    pane.setAlignment(javafx.geometry.Pos.CENTER);
		    pane.setPadding(new javafx.geometry.Insets(20));

		    dialog.setScene(new javafx.scene.Scene(pane, 400, 150));
		    dialog.showAndWait();
		}
	 private static class Snap {
		 int playerEnergy, opponentEnergy;
		 boolean playerShielded, opponentShielded;
		 int playerPos, opponentPos;
		}
		private Snap snapshot() {
		 Snap s = new Snap();
		 s.playerEnergy = game.getPlayer().getEnergy();
		 s.opponentEnergy = game.getOpponent().getEnergy();
		 s.playerShielded = game.getPlayer().isShielded();
		 s.opponentShielded= game.getOpponent().isShielded();
		 s.playerPos = game.getPlayer().getPosition();
		 s.opponentPos = game.getOpponent().getPosition();
		 return s;
		}
		private final java.util.Set<Integer> alreadyGrayed = new java.util.HashSet<>();

		private void refreshActivatedDoors() {
		    game.engine.cells.Cell[][] cells = game.getBoard().getBoardCells();
		    for (int row = 0; row < Constants.BOARD_ROWS; row++) {
		        for (int col = 0; col < Constants.BOARD_COLS; col++) {
		            game.engine.cells.Cell c = cells[row][col];
		            if (c instanceof game.engine.cells.DoorCell) {
		                game.engine.cells.DoorCell d = (game.engine.cells.DoorCell) c;
		                int idx = engineLinearIndex(row, col);
		                if (d.isActivated() && !alreadyGrayed.contains(idx)) {
		                    view.getBoardView().markDoorActivated(idx);
		                    alreadyGrayed.add(idx);
		                    logPanel.log("Door at cell " + idx + " activated.");
		                }
		            }
		        }
		    }
		}

		private int engineLinearIndex(int row, int col) {
		    int adjusted = (row % 2 != 0) ? Constants.BOARD_COLS - 1 - col : col;
		    return row * Constants.BOARD_COLS + adjusted;
		}

	 
	 
	}