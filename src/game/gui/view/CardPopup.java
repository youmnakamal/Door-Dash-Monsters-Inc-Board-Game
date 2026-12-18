package game.gui.view;

import game.engine.cards.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CardPopup {
    private final Card card;

    public CardPopup(Card card) { 
        this.card = card; 
    }

    public void show() {
        Stage dialog = new Stage();
        dialog.setTitle("🃏 Card drawn");

        Label header = new Label(card.getName() + " - " + cardKind(card));
        header.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #1F3864;");

        Label body = new Label(card.getDescription() + "\n\n" + extraDetails(card));
        body.setWrapText(true);
        body.setStyle("-fx-font-size: 13px;");

        Button ok = new Button("OK");
        ok.setStyle("-fx-font-size: 13px; -fx-padding: 6 20;");
        ok.setOnAction(e -> dialog.close());

        VBox pane = new VBox(12, header, body, ok);
        pane.setAlignment(Pos.CENTER);
        pane.setPadding(new Insets(20));

        dialog.setScene(new Scene(pane, 400, 200));
        dialog.showAndWait();
    }

    private String cardKind(Card c) {
        if (c instanceof SwapperCard) return "🔁 Swapper";
        if (c instanceof EnergyStealCard) return "⚡Energy Steal";
        if (c instanceof StartOverCard) return "⟳ Start Over";
        if (c instanceof ShieldCard) return "🛡 Shield";
        if (c instanceof ConfusionCard) return "🤔 Confusion";
        return "🃏 Card";
    }

    private String extraDetails(Card c) {
        if (c instanceof EnergyStealCard) 
            return "Steals " + ((EnergyStealCard) c).getEnergy() + " energy from the opponent.";
        if (c instanceof ConfusionCard) 
            return "Confuses both monsters for " + ((ConfusionCard) c).getDuration() + " turns.";
        if (c instanceof StartOverCard) 
            return c.isLucky() ? "Sends the opponent back to cell 0." : "Sends the player back to cell 0.";
        if (c instanceof ShieldCard) 
            return "Grants shield to the active player. Removes opponent's shield first.";
        if (c instanceof SwapperCard) 
            return "Swaps positions if the active player is behind.";
        return "";
    }
}