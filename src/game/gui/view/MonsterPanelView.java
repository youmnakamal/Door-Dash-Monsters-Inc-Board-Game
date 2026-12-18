package game.gui.view;
import javafx.geometry.Insets;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import game.engine.Board;
import game.engine.Role;
import game.engine.monsters.*;
public class MonsterPanelView {
 private final VBox root = new VBox(6);
 private final Monster monster;
 private final boolean isPlayer;
 private final Label nameLabel = new Label();
 private final Label typeLabel = new Label();
 private final Label originalLabel = new Label();
 private final Label currentRoleLabel = new Label();
 private final Label energyLabel = new Label();
 private final Label positionLabel = new Label();
 private final Label cardsLabel = new Label();
 private final Label statusLabel = new Label();
 public MonsterPanelView(Monster monster, boolean isPlayer) {
 this.monster = monster;
 this.isPlayer = isPlayer;
 String accent = isPlayer ? Theme.PLAYER_TOKEN_FILL : Theme.OPPONENT_TOKEN_FILL;
 root.setPadding(new Insets(12));
 root.setStyle("-fx-background-color: " + Theme.UI_PANEL +
		 "; -fx-border-color: " + accent +
		 "; -fx-border-width: 2; -fx-border-radius: 8; -fx-background-radius: 8;");
		 Label header = new Label(isPlayer ? "PLAYER" : "OPPONENT");
		 header.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: " +
		accent + ";");
		 nameLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: " +
		Theme.UI_PRIMARY + ";");
		 typeLabel.setStyle("-fx-font-size: 14px; -fx-font-style: italic; -fx-text-fill:#8b949e;");
		 originalLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #c9d1d9;");
		 currentRoleLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #c9d1d9;");
		 energyLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #ffd93d;");
		 positionLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #c9d1d9;");
		 cardsLabel.setStyle("-fx-font-size: 13px; -fx-text-fill: #c9d1d9;");
		 statusLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #ff6b6b; -fx-font-weight:bold;");
		 root.getChildren().addAll(header, nameLabel, typeLabel,
				    originalLabel, currentRoleLabel, energyLabel, positionLabel, cardsLabel, statusLabel);
		 refresh();
		 }
		 public VBox getRoot() { return root; }
		
		 private String getMonsterEmoji(Monster m) {
		        if (m instanceof Dasher) return "🏃";
		        if (m instanceof Dynamo) return "💪";
		        if (m instanceof MultiTasker) return "🌀";
		        if (m instanceof Schemer) return "🕵";
		        return "👾";
		    }
		 private String getRoleEmoji (Role m){
			 if (m == Role.LAUGHER){
				 return "😂";
			 }
			 else if (m == Role.SCARER){
				 return "👹";
			 }
			 return "👾";
		 }

public void refresh() {
	 nameLabel.setText(getMonsterEmoji(monster) + monster.getName());
	 typeLabel.setText(typeOf(monster));
	 originalLabel.setText("Original role: " + getRoleEmoji(monster.getOriginalRole()) + monster.getOriginalRole());
	 String roleLine = "Current role: " + getRoleEmoji(monster.getRole()) +  monster.getRole();
	 if (monster.isConfused()) roleLine += " (🤔 CONFUSED)";
	 currentRoleLabel.setText(roleLine);
	 currentRoleLabel.setStyle(monster.isConfused()
			 ? "-fx-font-size: 13px; -fx-text-fill: #ea80fc; -fx-font-weight: bold;"
			 : "-fx-font-size: 13px; -fx-text-fill: #c9d1d9;");
	 energyLabel.setText("⚡Energy: " + monster.getEnergy());
	 positionLabel.setText("📍Position: " + monster.getPosition());
	 cardsLabel.setText("🃏 Cards: " + Board.getCards().size());
	 statusLabel.setText(buildStatusLine());
	}
	private String typeOf(Monster m) {
	 if (m instanceof Dasher) return  "Dasher";
	 if (m instanceof Dynamo) return  "Dynamo";
	 if (m instanceof MultiTasker) return  "MultiTasker";
	 if (m instanceof Schemer) return  "Schemer";
	 return "Monster";
	}
	private String buildStatusLine() {
	 StringBuilder sb = new StringBuilder();
	 if (monster.isShielded()) sb.append("[🛡 SHIELD] ");
	 if (monster.isFrozen()) sb.append("[🧊 FROZEN] ");
	 if (monster.getConfusionTurns() > 0)
	 sb.append("🤔 Confusion: ").append(monster.getConfusionTurns()).append(" ");
	 if (monster instanceof Dasher) {
	 int t = ((Dasher) monster).getMomentumTurns();
	 if (t > 0) sb.append("❯❯❯❯ Momentum: ").append(t).append(" ");
	 }
	 if (monster instanceof MultiTasker) {
	 int t = ((MultiTasker) monster).getNormalSpeedTurns();
	 if (t > 0) sb.append("👓 Focus: ").append(t).append(" ");
	 }
	 if (sb.length() == 0) sb.append("No active effects");
	 return sb.toString();
	}
	
	}

