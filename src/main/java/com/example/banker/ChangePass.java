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

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;

public class ChangePass implements Initializable{
    @FXML
    private AnchorPane changePassPageId;
    @FXML
    private PasswordField currentPassId;
    @FXML
    private PasswordField newPassId;
    @FXML
    private Button okId;
    @FXML
    private Button backId;
    @FXML
    private Label statusId;

    private String username;
    private String password;

    public void setUsername(String username) {
        this.username = username;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        okId.setOnAction(Event -> {
            String temp = (username + "*" + newPassId.getText() + "*");
            String temp2 = (username + "*" + password + "*");
            String[] data = new String[100];
            int i=-1,j=-99;
            String nothing;
            if (currentPassId.getText().equals(password) && !(newPassId.getText().isEmpty()) && !(newPassId.getText().equals(password))) {
                try {
                    File admins = new File("Admins.txt");
                    Scanner reader = new Scanner(admins);
                    while (reader.hasNextLine()) {
                        i++;
                        if (reader.nextLine().equals(temp2))
                            j=i;
                    }
                    reader.close();
                    reader = new Scanner(admins);
                    i=-1;
                    while (reader.hasNextLine()) {
                        i++;
                        if (i!=j)
                            data[i] = reader.nextLine();
                        else
                            nothing = reader.nextLine();
                    }
                    reader.close();
                }
                catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }
                try {
                    FileWriter writer = new FileWriter("Admins.txt");
                    for (i=0 ; i<data.length ; i++) {
                        if (data[i]!=null)
                            writer.write(data[i] + "\n");
                    }
                    writer.write(temp);
                    writer.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                statusId.setText("Password updated successfully!");
            }
            else if (!(currentPassId.getText().equals(password))) {
                statusId.setText("The Password is wrong!");
            }
            else if (currentPassId.getText().equals(password) && newPassId.getText().isEmpty()) {
                statusId.setText("The new Password is not acceptable!");
            }
            else if (currentPassId.getText().equals(password) && newPassId.getText().equals(password)) {
                statusId.setText("The new Password is duplicate!");
            }
        });
        backId.setOnAction(Event -> {
            changePassPageId.getScene().getWindow().hide();
            Stage menuStage = new Stage();
            FXMLLoader menuLoader = new FXMLLoader(HelloApplication.class.getResource("menu.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(menuLoader.load(), 600, 400);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            menuStage.setTitle("Menu");
            menuStage.setScene(scene);
            menuStage.show();
        });
    }
}