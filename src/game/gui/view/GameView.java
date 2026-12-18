package game.gui.view;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
public class GameView {
 private final BorderPane root = new BorderPane();
 private final BoardView boardView = new BoardView();
 private final VBox leftColumn = new VBox(16);
 private final VBox rightColumn = new VBox(16);
 private final ControlsBar controls = new ControlsBar();
 public GameView() {
 root.setStyle("-fx-background-color: " + Theme.UI_BG + ";");
 root.setPadding(new Insets(16));
 HBox boardWrap = new HBox(boardView.getRoot());
 boardWrap.setAlignment(Pos.CENTER);
 root.setCenter(boardWrap);
 leftColumn.setPrefWidth(300);
 leftColumn.setStyle("-fx-padding: 8;");
 root.setLeft(leftColumn);
 rightColumn.setPrefWidth(300);
 rightColumn.setStyle("-fx-padding: 8;");
 root.setRight(rightColumn);
 root.setBottom(controls.getRoot());
 }
 public BorderPane getRoot() { return root; }
 public BoardView getBoardView(){ return boardView; }
 public VBox getLeftColumn() { return leftColumn; }
 public VBox getRightColumn() { return rightColumn; }
 public ControlsBar getControls(){ return controls; }
}