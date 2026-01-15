import javafx.application.Application;

import javafx.scene.Scene;

import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.BorderPane;


import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import java.awt.*;

public class JavaFXTemplate extends Application {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		launch(args);
	}

	//feel free to remove the starter code from this method
	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub
		BorderPane borderPane = new BorderPane();
		borderPane.setStyle("-fx-background-color: #008B8B;");
		primaryStage.setTitle("Yusuf Ahmedjeelani Homework 3");


		Button b1 = new Button("button 1");
		b1.setStyle("-fx-background-color: #FAFAD2;");

		Button b2 = new Button("button 2");
		b2.setStyle("-fx-background-color: #FAFAD2;");


		TextField t1 = new TextField("enter text here then press button 1"); //Center textfield
		t1.setStyle("-fx-background-color: #FAFAD2;");


		TextField t2 = new TextField("final string goes here"); //right textfield
		t2.setStyle("-fx-background-color: #7FFFD4;");
		t2.setPrefWidth(500); //So t2 fits on the borderPane
		t2.setEditable(false); //Cant edit right textfield

		VBox v1 = new VBox(b1, b2);
		HBox h1 = new HBox(v1, t1, t2);

		borderPane.setLeft(v1);
		borderPane.setCenter(t1);
		borderPane.setRight(t2);

		b1.setOnAction(event -> {
			String text = t1.getText();
			t2.setText(text + " : from the center text field!");
			b1.setDisable(true);
			b1.setText("pressed");
		}); //LAMBDA FUNCTION FOR B1

		b2.setOnAction(event -> {
			t1.clear();
			t2.setText("final string goes here");
			b1.setDisable(false);
			b1.setText("button 1");
		}); //LAMBDA FUNCTION FOR B2


		Scene scene = new Scene(borderPane, 800,600);
		primaryStage.setScene(scene);
		primaryStage.show();
	}

}
