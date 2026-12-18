package game.gui.controller;
import javafx.scene.Scene;
import game.engine.monsters.Monster;
import game.gui.app.GameApp;
import game.gui.view.Theme;
import game.gui.view.WinView;
public class WinController {
 private final WinView view;
 public WinController(Monster winner, Monster player, Monster opponent) {
 this.view = new WinView(winner, player, opponent);
 view.getRestartButton().setOnAction(e ->
 GameApp.setScene(new StartController().buildScene()));
 }
 public Scene buildScene() {
 return new Scene(view.getRoot(), Theme.WINDOW_W, Theme.WINDOW_H);
 }
}
