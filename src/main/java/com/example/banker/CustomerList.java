package com.example.banker;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Scanner;

public class CustomerList implements Initializable {

    @FXML
    private AnchorPane customerListPageId;

    @FXML
    private Button backId;

    @FXML
    private TableView<CustomerData> tableId;

    @FXML
    private TableColumn<CustomerData, String> numberId;

    @FXML
    private TableColumn<CustomerData, String> nameId;

    @FXML
    private TableColumn<CustomerData, String> codeId;

    @FXML
    private TableColumn<CustomerData, String> cardId;

    private ObservableList<CustomerData> customerDataList = FXCollections.observableArrayList();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        File customers = new File("Customers.txt");
        try (Scanner reader = new Scanner(customers)) {
            int lineNumber = 0;
            while (reader.hasNextLine()) {
                lineNumber++;
                String line = reader.nextLine();
                String[] parts = line.split("\\*\\|\\*\\|\\*");
                if (parts.length == 3) {
                    String fullName = parts[0];
                    String nationalCode = parts[1];
                    String cardNumber = parts[2];
                    customerDataList.add(new CustomerData(Integer.toString(lineNumber), fullName, nationalCode, cardNumber));
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        backId.setOnAction(Event -> {
            customerListPageId.getScene().getWindow().hide();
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

        numberId.setCellValueFactory(new PropertyValueFactory<>("numberData"));
        nameId.setCellValueFactory(new PropertyValueFactory<>("nameData"));
        codeId.setCellValueFactory(new PropertyValueFactory<>("codeData"));
        cardId.setCellValueFactory(new PropertyValueFactory<>("cardData"));

        tableId.setItems(customerDataList);
    }
}