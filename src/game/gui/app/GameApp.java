package game.gui.app;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class GameApp extends Application {

private static Stage primaryStage;

public void start(Stage stage) {
	primaryStage = stage;
	 stage.setTitle("DooR DasH: Scare vs Laugh Touchdown");
	 stage.setResizable(false);
	 stage.setScene(new game.gui.controller.StartController().buildScene());
	 stage.show();
	}
	
	public static void setScene(Scene scene) {
	primaryStage.setScene(scene);
	}
	public static Stage getPrimaryStage() {
	return primaryStage;
	}
	
	public static void main(String[] args) {
	launch(args);
	} 
	
}
	


