package game.gui.view;


import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
public class LogPanel {
 private final VBox lines = new VBox(2);
 private final ScrollPane root;
 public LogPanel() {
 root = new ScrollPane(lines);
 root.setFitToWidth(true);
 root.setPrefHeight(250);
 root.setStyle("-fx-background: #0d1117; -fx-background-color: #0d1117; -fx-border-color: #30363d; -fx-border-width: 1;");
 lines.setStyle("-fx-background-color: #0d1117; -fx-padding: 4;");
 }
 public void log(String message) {
 Label l = new Label(message);
 l.setStyle("-fx-font-size: 11px; -fx-text-fill: #8b949e; -fx-wrap-text: true; -fx-padding: 2 4 2 4; -fx-border-color: transparent transparent #21262d transparent; -fx-border-width: 0 0 1 0;");
 lines.getChildren().add(0, l);
 if (lines.getChildren().size() > 60) lines.getChildren().remove(0);
 javafx.application.Platform.runLater(() -> root.setVvalue(1.0));
 }
 public ScrollPane getRoot() { return root; }
 }

