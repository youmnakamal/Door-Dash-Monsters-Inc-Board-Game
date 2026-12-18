package game.gui.view;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import game.engine.Constants;
import game.engine.Role;
import game.engine.cells.*;
import game.engine.monsters.Monster;
import javafx.util.Duration;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.animation.Interpolator;
import javafx.animation.SequentialTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;

public class BoardView {

    private final Pane root = new Pane();
    private final Map<Integer, StackPane> cellNodes = new HashMap<>();
    private final Circle playerToken = new Circle(Theme.CELL_SIZE * 0.32);
    private final Circle opponentToken = new Circle(Theme.CELL_SIZE * 0.32);

    
    private static final Map<String, Image> IMAGE_CACHE = new HashMap<>();

    public BoardView() {
        int side = Constants.BOARD_COLS * (Theme.CELL_SIZE + Theme.BOARD_GAP);
        root.setPrefSize(side, side);
        root.setStyle("-fx-background-color: " + Theme.UI_PANEL + "; -fx-padding: 4;");

        playerToken.setFill(Color.web(Theme.PLAYER_TOKEN_FILL));
        opponentToken.setFill(Color.web(Theme.OPPONENT_TOKEN_FILL));
        playerToken.setStroke(Color.web(Theme.PLAYER_TOKEN_FILL));
        playerToken.setStrokeWidth(2);
        opponentToken.setStroke(Color.web(Theme.OPPONENT_TOKEN_FILL));
        opponentToken.setStrokeWidth(2);
        playerToken.setEffect(
        	    new javafx.scene.effect.DropShadow(
        	        20,
        	        Color.web(Theme.PLAYER_TOKEN_FILL)
        	    )
        	);
        opponentToken.setEffect(
        	    new javafx.scene.effect.DropShadow(
        	        20,
        	        Color.web(Theme.OPPONENT_TOKEN_FILL)
        	    )
        	);
    }

    public Pane getRoot() { return root; }

       public void preloadImages(Cell[][] boardCells) {
        String[] fixedKeys = {"door_scarer", "door_laugher", "door_used", "card_cell", "conveyor", "sock"};
        for (String key : fixedKeys) {
            loadImage(key);
        }

        for (int row = 0; row < Constants.BOARD_ROWS; row++) {
            for (int col = 0; col < Constants.BOARD_COLS; col++) {
                Cell c = boardCells[row][col];
                if (c instanceof MonsterCell) {
                    String name = ((MonsterCell) c).getCellMonster().getName().toLowerCase().trim();
                    loadImage(name);
                }
            }
        }
    }

    private void loadImage(String key) {
        if (IMAGE_CACHE.containsKey(key)) return;
        java.io.File file = new java.io.File("images/" + key + ".png");
        if (file.exists()) {
            Image img = new Image(file.toURI().toString(), false);
            if (!img.isError()) {
                IMAGE_CACHE.put(key, img);
                System.out.println("Loaded: " + file.getName());
            } else {
                System.out.println("Error loading: " + file.getName());
            }
        } else {
            System.out.println("NOT FOUND: " + key + ".png");
        }
    }
    private double[] positionFor(int index) {
        int row = index / Constants.BOARD_COLS;
        int col = index % Constants.BOARD_COLS;
        if (row % 2 != 0) col = Constants.BOARD_COLS - 1 - col;
        int displayRow = Constants.BOARD_ROWS - 1 - row;
        double x = col * (Theme.CELL_SIZE + Theme.BOARD_GAP);
        double y = displayRow * (Theme.CELL_SIZE + Theme.BOARD_GAP);
        return new double[]{x, y};
    }

    public void renderBoard(Cell[][] boardCells) {
        preloadImages(boardCells);
        root.getChildren().clear();
        cellNodes.clear();
        for (int row = 0; row < Constants.BOARD_ROWS; row++) {
            for (int col = 0; col < Constants.BOARD_COLS; col++) {
                int index = linearIndex(row, col);
                Cell c = boardCells[row][col];
                StackPane node = buildCellNode(index, c);
                double[] pos = positionFor(index);
                node.setLayoutX(pos[0]);
                node.setLayoutY(pos[1]);
                cellNodes.put(index, node);
                root.getChildren().add(node);
            }
        }
        root.getChildren().addAll(playerToken, opponentToken);
    }

    private int linearIndex(int row, int col) {
        int adjusted = (row % 2 != 0) ? Constants.BOARD_COLS - 1 - col : col;
        return row * Constants.BOARD_COLS + adjusted;
    }

    private StackPane buildCellNode(int index, Cell c) {
        StackPane pane = new StackPane();
        pane.setOnMouseEntered(e ->
        pane.setStyle(
            pane.getStyle() +
            "-fx-effect: dropshadow(gaussian, gold, 12, 0.5, 0, 0);"
        )
    );

    pane.setOnMouseExited(e ->
        pane.setStyle(
            pane.getStyle().replace(
                "-fx-effect: dropshadow(gaussian, gold, 12, 0.5, 0, 0);",
                ""
            )
        )
    );
        pane.setPrefSize(Theme.CELL_SIZE, Theme.CELL_SIZE);
        String bg = Theme.NORMAL_BG;

        if (c instanceof DoorCell) {
            DoorCell d = (DoorCell) c;
            bg = (d.getRole() == Role.SCARER) ? Theme.SCARER_DOOR : Theme.LAUGHER_DOOR;
            if (d.isActivated()) bg = Theme.DOOR_USED;
        } else if (c instanceof MonsterCell) {
            bg = Theme.MONSTER_CELL;
        } else if (c instanceof CardCell) {
            bg = Theme.CARD_CELL;
        } else if (c instanceof ConveyorBelt) {
            bg = Theme.CONVEYOR_CELL;
        } else if (c instanceof ContaminationSock) {
            bg = Theme.SOCK_CELL;
        }

        pane.setStyle("-fx-background-color: " + bg + "; -fx-border-color: " + bg + "; -fx-border-width: 2;");
        pane.setEffect(new javafx.scene.effect.DropShadow(14, 0, 0, javafx.scene.paint.Color.web(bg)));

        
        String imageKey = getCellImageKey(c);
        if (imageKey != null && IMAGE_CACHE.containsKey(imageKey)) {
            Image img = IMAGE_CACHE.get(imageKey);
            ImageView iv = new ImageView(img);
            iv.setFitWidth(Theme.CELL_SIZE - 8);
            iv.setFitHeight(Theme.CELL_SIZE - 8);
            iv.setPreserveRatio(true);
            iv.setOpacity(0.85);
            pane.getChildren().add(iv);
        }
        
        Label idx = new Label(String.valueOf(index));
        idx.setStyle("-fx-font-size: 9px; -fx-text-fill: #8b949e;");
        StackPane.setAlignment(idx, javafx.geometry.Pos.TOP_LEFT);
        StackPane.setMargin(idx, new Insets(2, 0, 0, 4));
        pane.getChildren().add(idx);
     // Add energy label for MonsterCell and DoorCell
        if (c instanceof MonsterCell) {
            int energy = ((MonsterCell) c).getCellMonster().getEnergy();

            Label energyLabel = new Label(String.valueOf(energy));
            energyLabel.setStyle(
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;" +
                "-fx-background-color: rgba(0,0,0,0.6);" +
                "-fx-padding: 2 4 2 4;" +
                "-fx-background-radius: 10;"
            );

            StackPane.setAlignment(energyLabel, javafx.geometry.Pos.BOTTOM_RIGHT);
            StackPane.setMargin(energyLabel, new Insets(0, 4, 4, 0));
            pane.getChildren().add(energyLabel);
        }

        else if (c instanceof DoorCell) {
            int energy = ((DoorCell) c).getEnergy();

            Label energyLabel = new Label(String.valueOf(energy));
            energyLabel.setStyle(
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: yellow;" +
                "-fx-background-color: rgba(0,0,0,0.6);" +
                "-fx-padding: 2 4 2 4;" +
                "-fx-background-radius: 10;"
            );

            StackPane.setAlignment(energyLabel, javafx.geometry.Pos.BOTTOM_RIGHT);
            StackPane.setMargin(energyLabel, new Insets(0, 4, 4, 0));
            pane.getChildren().add(energyLabel);
        }

        return pane;
    }

    private String getCellImageKey(Cell c) {
        if (c instanceof MonsterCell) {
            return ((MonsterCell) c).getCellMonster().getName().toLowerCase().trim();
        } else if (c instanceof DoorCell) {
            DoorCell d = (DoorCell) c;
            if (d.isActivated()) return "door_used";
            return d.getRole() == Role.SCARER ? "door_scarer" : "door_laugher";
        } else if (c instanceof CardCell) {
            return "card_cell";
        } else if (c instanceof ConveyorBelt) {
            return "conveyor";
        } else if (c instanceof ContaminationSock) {
            return "sock";
        }
        return null;
    }

    private int currentPlayerPos = 0;
    private int currentOpponentPos = 0;

    public void setPlayerPosition(int newIndex) {
        animateTokenMovement(playerToken, currentPlayerPos, newIndex, false);
        currentPlayerPos = newIndex;
    }

    public void setOpponentPosition(int newIndex) {
        animateTokenMovement(opponentToken, currentOpponentPos, newIndex, true);
        currentOpponentPos = newIndex;
    }
    private void animateTokenMovement(Circle token, int oldIndex, int newIndex, boolean offset) {

        SequentialTransition sequence = new SequentialTransition();

        for (int i = oldIndex + 1; i <= newIndex; i++) {

            double[] pos = positionFor(i);

            double cx = pos[0] + Theme.CELL_SIZE / 2.0 + (offset ? 10 : -10);
            double cy = pos[1] + Theme.CELL_SIZE / 2.0 + (offset ? 6 : -6);

            Timeline step = new Timeline(
                new KeyFrame(
                    Duration.millis(120),
                    new KeyValue(token.centerXProperty(), cx, Interpolator.EASE_BOTH),
                    new KeyValue(token.centerYProperty(), cy, Interpolator.EASE_BOTH)
                )
            );

            sequence.getChildren().add(step);
        }

        sequence.play();
    }


    public void markDoorActivated(int index) {
        StackPane node = cellNodes.get(index);
        if (node == null) return;
        node.setStyle("-fx-background-color: " + Theme.DOOR_USED + "; -fx-border-color: " + Theme.DOOR_USED + "; -fx-border-width: 1;");
        node.setEffect(new javafx.scene.effect.DropShadow(6, 0, 0, javafx.scene.paint.Color.web(Theme.DOOR_USED)));

        
        if (IMAGE_CACHE.containsKey("door_used")) {
            
            node.getChildren().removeIf(child -> child instanceof javafx.scene.image.ImageView);
            
            javafx.scene.image.ImageView iv = new javafx.scene.image.ImageView(IMAGE_CACHE.get("door_used"));
            iv.setFitWidth(Theme.CELL_SIZE - 8);
            iv.setFitHeight(Theme.CELL_SIZE - 8);
            iv.setPreserveRatio(true);
            iv.setOpacity(0.85);
            
            node.getChildren().add(0, iv);
        }
    }
    
    public void snapPlayerPosition(int index) {
        currentPlayerPos = index;
        snapToken(playerToken, index, false);
    }

    public void snapOpponentPosition(int index) {
        currentOpponentPos = index;
        snapToken(opponentToken, index, true);
    }

    private void snapToken(Circle token, int index, boolean offset) {

        double[] pos = positionFor(index);

        double cx = pos[0] + Theme.CELL_SIZE / 2.0 + (offset ? 10 : -10);
        double cy = pos[1] + Theme.CELL_SIZE / 2.0 + (offset ? 6 : -6);

        token.setCenterX(cx);
        token.setCenterY(cy);
    }
    public void playLandingEffect(Cell cell, int index) {

        StackPane target = cellNodes.get(index);

        if (target == null)
            return;

        // SOCK SHAKE
        if (cell instanceof ContaminationSock) {

            TranslateTransition shake = new TranslateTransition(Duration.millis(60), target);
            shake.setByX(10);
            shake.setCycleCount(6);
            shake.setAutoReverse(true);
            shake.play();
        }

        // CARD BOUNCE
        else if (cell instanceof CardCell) {

            ScaleTransition bounce = new ScaleTransition(Duration.millis(250), target);
            bounce.setToX(1.2);
            bounce.setToY(1.2);
            bounce.setCycleCount(2);
            bounce.setAutoReverse(true);
            bounce.play();
        }
     // MONSTER SPIN
        else if (cell instanceof MonsterCell) {

            RotateTransition rotate = new RotateTransition(Duration.millis(400), target);
            rotate.setByAngle(360);
            rotate.play();
        }

        // DOOR PULSE
        else if (cell instanceof DoorCell) {

            ScaleTransition pulse = new ScaleTransition(Duration.millis(300), target);
            pulse.setToX(1.15);
            pulse.setToY(1.15);
            pulse.setCycleCount(2);
            pulse.setAutoReverse(true);
            pulse.play();
        }
    }
}