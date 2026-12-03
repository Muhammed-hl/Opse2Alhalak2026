package main;

import gui.guiFahrraeder.FahrradControl;
import gui.guiFahrraederUndZubehoer.FahrraederUndZubehoerControl;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new FahrradControl(primaryStage);
		Stage stage = new Stage();
		new FahrraederUndZubehoerControl(stage);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
