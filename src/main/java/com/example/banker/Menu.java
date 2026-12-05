package com.example.banker;

import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Menu implements Initializable {
    @FXML
    private AnchorPane menuPageId;
    @FXML
    private Button changePassId;
    @FXML
    private Button newCustomerId;
    @FXML
    private Button customerListId;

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
        changePassId.setOnAction(Event -> {
            menuPageId.getScene().getWindow().hide();
            Stage changePassStage = new Stage();
            FXMLLoader changePassLoader = new FXMLLoader(HelloApplication.class.getResource("change-pass.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(changePassLoader.load(), 525, 350);
                ChangePass changePass = changePassLoader.getController();
                changePass.setUsername(username);
                changePass.setPassword(password);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            changePassStage.setTitle("Change Password");
            changePassStage.setScene(scene);
            changePassStage.show();
        });

        newCustomerId.setOnAction(Event -> {
            menuPageId.getScene().getWindow().hide();
            Stage newCustomerStage = new Stage();
            FXMLLoader newCustomerLoader = new FXMLLoader(HelloApplication.class.getResource("new-customer.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(newCustomerLoader.load(), 600,400);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            newCustomerStage.setTitle("New Customer");
            newCustomerStage.setScene(scene);
            newCustomerStage.show();
        });
        customerListId.setOnAction(Event -> {
            menuPageId.getScene().getWindow().hide();
            Stage customerListStage = new Stage();
            FXMLLoader customerListLoader = new FXMLLoader(HelloApplication.class.getResource("customer-list.fxml"));
            Scene scene = null;
            try {
                scene = new Scene(customerListLoader.load(), 600,400);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            customerListStage.setTitle("Customer List");
            customerListStage.setScene(scene);
            customerListStage.show();
        });
    }
}