package com.example.banker;

import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.*;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;
import java.lang.String;


public class HelloController implements Initializable {
    @FXML
    private TextField usernameId;
    @FXML
    private PasswordField passwordId;
    @FXML
    private Label statusId;
    @FXML
    private AnchorPane mainPageId;
    @FXML
    private Button loginId;

    private String username;
    private String password;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loginId.setOnAction(Event -> {
            username = usernameId.getText();
            password = passwordId.getText();
            String[] data = new String[100];
            int i = -1;
            try {
                File admins = new File("Admins.txt");
                Scanner reader = new Scanner(admins);
                while (reader.hasNextLine()) {
                    i++;
                    data[i] = reader.nextLine();
                }
                reader.close();
                }
            catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
            String temp = (usernameId.getText() + "*" + passwordId.getText() + "*");
            for ( i=0 ; i< data.length ; i++ ) {
                if ( temp.equals(data[i]) ) {
                    mainPageId.getScene().getWindow().hide();
                    Stage menuStage = new Stage();
                    FXMLLoader menuLoader = new FXMLLoader(HelloApplication.class.getResource("menu.fxml"));
                    Scene scene = null;
                    try {
                        scene = new Scene(menuLoader.load(), 600, 400);
                        Menu menu = menuLoader.getController();
                        menu.setUsername(username);
                        menu.setPassword(password);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                    menuStage.setTitle("Menu");
                    menuStage.setScene(scene);
                    menuStage.show();
                    break;
                }
                else{
                    statusId.setText("Your Username or Password is Wrong!");
                }
            }
        });
    }
}