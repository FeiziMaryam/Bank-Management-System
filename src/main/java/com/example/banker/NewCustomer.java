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
import java.util.Random;
import java.util.ResourceBundle;

import java.math.*;
import java.util.Scanner;

public class NewCustomer implements Initializable {
    @FXML
    private TextField firstNameId;
    @FXML
    private TextField lastNameId;
    @FXML
    private TextField identityId;
    @FXML
    private AnchorPane newCustomerPageId;
    @FXML
    private Button createId;
    @FXML
    private Button backId;
    @FXML
    private Label statusId;

    private String fullname;
    private String nationalCode;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        createId.setOnAction(Event -> {
            if (firstNameId.getText().isEmpty() || lastNameId.getText().isEmpty() || identityId.getText().isEmpty()) {
                statusId.setText("Please fill in all items.");
            }

            else if (!(firstNameId.getText().matches(".*\\d.*")) && !(lastNameId.getText().matches(".*\\d.*")) && identityId.getText().matches("\\d+")) {
                int i=0;
                int endOfCard = 5240;
                String startOfCard = "6037-1039-2369-";
                File customers = new File("Customers.txt");
                Scanner reader = null;
                try {
                    reader = new Scanner(customers);
                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }
                while (reader.hasNextLine()) {
                    reader.nextLine();
                    i++;
                }
                reader.close();
                String cardNumber = startOfCard + (endOfCard + i * 6);
                fullname = firstNameId.getText() + " " + lastNameId.getText();
                nationalCode = identityId.getText();
                FileWriter writer = null;
                try {
                    writer = new FileWriter("Customers.txt",true);
                    writer.write(fullname + "*|*|*" + nationalCode + "*|*|*" + cardNumber + "\n");
                    writer.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                statusId.setText("New customer added successfully!");
            }

            else
                statusId.setText("Please Fill in the items Correctly!");

        });
        backId.setOnAction(Event -> {
            newCustomerPageId.getScene().getWindow().hide();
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
