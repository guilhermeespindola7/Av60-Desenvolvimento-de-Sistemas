package gui;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class ViewController3 {
	
	private Stage stage;
	private Scene scene;
	private Parent parent;
	
	@FXML

	private Rectangle myRectangle;

	@FXML

	private double x;

	@FXML

	private double y;

	@FXML

	public void onDireita(ActionEvent e) {
		myRectangle.setTranslateX(x+=10);
	}

	@FXML

	public void onEsquerda(ActionEvent e) {
		myRectangle.setTranslateX(x-=10);
	}

	@FXML 
	
	public void onCima(ActionEvent e) {
		myRectangle.setTranslateY(y-=10);
	}
	
	@FXML
	
	public void onBaixo(ActionEvent e) {
		myRectangle.setTranslateY(y+=10);
	}
	
	public void switchScene(ActionEvent e) throws IOException {
	    Parent parent = FXMLLoader.load(getClass().getResource("View1.fxml"));
	    stage = (Stage)((Node)e.getSource()).getScene().getWindow();
	    scene = new Scene(parent);
	    stage.setScene(scene);
	    stage.show();
	}
	
	public void switchScene1(ActionEvent e) throws IOException {
	    Parent parent = FXMLLoader.load(getClass().getResource("View2.fxml"));
	    stage = (Stage)((Node)e.getSource()).getScene().getWindow();
	    scene = new Scene(parent);
	    stage.setScene(scene);
	    stage.show();
	}
	
	public void switchScene2(ActionEvent e) throws IOException {
	    Parent parent = FXMLLoader.load(getClass().getResource("View3.fxml"));
	    stage = (Stage)((Node)e.getSource()).getScene().getWindow();
	    scene = new Scene(parent);
	    stage.setScene(scene);
	    stage.show();
	}
	
	public void switchScene3(ActionEvent e) throws IOException {
	    Parent parent = FXMLLoader.load(getClass().getResource("View4.fxml"));
	    stage = (Stage)((Node)e.getSource()).getScene().getWindow();
	    scene = new Scene(parent);
	    stage.setScene(scene);
	    stage.show();
	}

}
