package com.example.contacts;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class ContactApp extends Application {
    private TextField nameField;
    private TextField emailField;
    private TextField phoneField;
    private List<Contact> contacts = new ArrayList<Contact>();
    private Label display;
    private Label title;

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Contact App");

        Scene scene = new Scene(createMainMenu(), 700, 700);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
        scene.setOnKeyPressed(new EventHandler<KeyEvent>() {
            @Override
            public void handle(KeyEvent keyEvent) {
                if(keyEvent.getCode() == KeyCode.ENTER) {
                    addContact();
                } else if (keyEvent.getCode() == KeyCode.ESCAPE){
                    clear();
                }
            }
        });


    }

    private VBox createMainMenu() {

       VBox mainLayout = new VBox();

        mainLayout.setPadding(new Insets(20, 20, 20,20));
        mainLayout.setStyle("-fx-background-color: linear-gradient(to bottom, #F277E2, #D8B5E8);");

        display = new Label(" ");
        title = new Label("Kiley's Digital Contact App");
        title.setAlignment(Pos.TOP_LEFT );
        title.setStyle("-fx-font-size: 20px; -fx-padding: 0px; " + " -fx-text-fill: black: " + "-fx-font-family: 'Courier New' , monospace;");
        display.setAlignment(Pos.BOTTOM_CENTER );
        display.setPadding(new Insets(10,10,10,10));
        display.setStyle("-fx-font-size: 12px; -fx-padding: 10px; " + "-fx-background-color: #F7F5F7; -fx-text-fill: black: " + "-fx-font-family: 'Courier New' , monospace;");
        ScrollPane scroll = new ScrollPane();
        scroll.setContent(display);

        mainLayout.getChildren().addAll(title,createWordGrid(),buttonRow(),scroll);

        return mainLayout;
    }

    private GridPane createWordGrid() {
        GridPane wordGrid = new GridPane();
        wordGrid.setHgap(150);
        wordGrid.setVgap(10);

        //am I using the nameField stuff right? I want it to set the open spaces to the variables made at the beginning(I forget what they are called) so I can access them in my clear method
        //this part creates screen with grid pane for name and textField so now I need to add an Hbox for the buttons
        String[][] basicInfo = {
                {"Name:", "enter name"},
                {"Email:", "enter email"},
                {"Phone:", "enter phone number"},
        };
        for(int row = 0; row<basicInfo.length; row++) {
            for(int col = 0; col<basicInfo[row].length; col++) {
            String holder = basicInfo[row][col];
            if(col==1 && row ==0) {
                nameField = new TextField();
                nameField.setPromptText(holder);
               wordGrid.add(nameField,row,col,2, 1);
             } else if (col==1 && row==1) {
                emailField = new TextField();
                emailField.setPromptText(holder);
                wordGrid.add(emailField,row,col,2, 1);
            } else if (col==1 && row==2 ) {
                phoneField = new TextField();
                phoneField.setPromptText(holder);
                wordGrid.add(phoneField,row,col,2, 1);
            } else {
                Label tempLabel = new Label(basicInfo[row][col]);
              wordGrid.add(tempLabel, row, col);
             }
            }
        }
        return wordGrid;

    }
    //this creates the row of buttons, now I have to assign what each button does
    private HBox buttonRow() {
        HBox hButton = new HBox(10);
        hButton.setAlignment(Pos.BOTTOM_CENTER);
        hButton.setPadding(new Insets(20,0,10,0));
        Button ac = new Button("Add Contact");
        Button cf = new Button("Clear Fields");
        Button da = new Button("Display All");
        ac.setOnAction(e -> handleButtonClick(ac.getText()));
        cf.setOnAction(e -> handleButtonClick(cf.getText()));
        da.setOnAction(e -> handleButtonClick(da.getText()));

        hButton.getChildren().addAll(ac, cf, da);
        return hButton;
    }

    private void handleButtonClick(String buttonText) {
        //this sets what button does when clicked
       switch(buttonText) {
           case "Clear Fields" :
               clear();
               break;
           case "Add Contact" :
               addContact();
               break;
           case "Display All" :
               displayAllContacts();
               break;
           }

       }

       private void clear() {
        phoneField.setText("");
        emailField.setText("");
        nameField.setText("");
        nameField.requestFocus();
        //set all textfields to 0
     }

     private void addContact() {
        String n = nameField.getText();
        String e = emailField.getText();
        String p = phoneField.getText();
        if (isCheckFieldsBlank()==true || isPhoneNumber() == true)
        {
            display.setText("error");
        } else {
            contacts.add(new Contact(n, e, p));
            clear();
            display.setText("Contact has been added");
        }
        //What does success message is displayed mean and how do I make escape and enter do things
     }

     private boolean isCheckFieldsBlank() {
        if (emailField.equals("") || phoneField.equals("") || nameField.equals("") || !emailField.getText().contains("@")) {
            return true;
         }
             return false;
     }

     private boolean isPhoneNumber() {
        String numberWithoutDash = "";
        String old = phoneField.getText();
        for (int i = 0; i<old.length(); i++) {
            if (old.substring(i,i+1).equals("-")) {

            } else {
                numberWithoutDash += old.substring(i,i+1);
                System.out.println(numberWithoutDash);
                old = old.substring(i+1);
                i=0;
            }
        }

        try {
           int phoneNumber = Integer.parseInt(numberWithoutDash);
        } catch (NumberFormatException e) {
            return true;
        }
        return false;
     }


     private void displayAllContacts() {
        String allContacts = "";
        for(int i = 0; i<contacts.size(); i++ ) {
            String na = contacts.get(i).getName();
            String em = contacts.get(i).getEmail();
            String pn = contacts.get(i).getPhoneNumber();
            allContacts += "Name: " + na + " | Email: " + em + " | Phone Number: " + pn + "\n" ;
        }
        display.setText(allContacts);
     }

}
