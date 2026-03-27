package com.example;

import java.util.Scanner;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Main extends Application {
    TextField display=new TextField();
    private double num1=0;
    private String operator="";

    public static void main(String[] args) {
        System.out.println("Hello world!");
        launch();
    }

    @Override
    public void start(Stage stage) throws Exception {
    
        display.setEditable(false);
        display.setPrefHeight(50);

        GridPane gridPane=new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(10);
       
        Button button0=new Button("0");
        Button button1=new Button("1");
        Button button2=new Button("2");
        Button button3=new Button("3");
        Button button4=new Button("4");
        Button button5=new Button("5");
        Button button6=new Button("6");
        Button button7=new Button("7");
        Button button8=new Button("8");
        Button button9=new Button("9");

        Button addButton=new Button("+");
        Button subButton=new Button("-");
        Button mulButton=new Button("*");
        Button divButton=new Button("/");
        Button equalButton=new Button("=");
        Button clearButton=new Button("C");

        button0.setOnAction(e -> display.appendText("0"));
        button1.setOnAction(e-> display.appendText("1"));
        button2.setOnAction(e-> display.appendText("2"));
        button3.setOnAction(e -> display.appendText("3"));
        button4.setOnAction(e-> display.appendText("4"));
        button5.setOnAction(e-> display.appendText("5"));
        button6.setOnAction(e-> display.appendText("6"));
        button7.setOnAction(e-> display.appendText("7"));
        button8.setOnAction(e -> display.appendText("8"));
        button9.setOnAction(e-> display.appendText("9"));

        addButton.setOnAction(e-> setOperator("+"));
        subButton.setOnAction(e-> setOperator("-"));
        mulButton.setOnAction(e-> setOperator("*"));
        divButton.setOnAction(e-> setOperator("/"));

        equalButton.setOnAction(e-> calculator());

        clearButton.setOnAction(e->{
            display.clear();
            num1=0;
            operator="";
        });

        gridPane.add(display, 0, 0,4,1);

        gridPane.add(button7, 0, 1);
        gridPane.add(button8, 1, 1);
        gridPane.add(button9, 2, 1);
        gridPane.add(divButton, 3, 1);

        gridPane.add(button4, 0, 2);
        gridPane.add(button5, 1, 2);
        gridPane.add(button6, 2, 2);
        gridPane.add(mulButton, 3, 2);

        gridPane.add(button1, 0, 3);
        gridPane.add(button2, 1, 3);
        gridPane.add(button3, 2, 3);
        gridPane.add(subButton, 3,3);;

        gridPane.add(button0, 0, 4);
        gridPane.add(clearButton, 1, 4);
        gridPane.add(equalButton, 2, 4);
        gridPane.add(addButton, 3, 4);

        Scene scene=new Scene(gridPane,500,700);
        stage.setTitle("JavaFX Calculator");
        stage.setScene(scene);
        stage.show();

    }

    private void calculator() {
        Double num2=Double.parseDouble(display.getText());
        double result=0;

        switch (operator) {
            case "+":
                result=num1+num2;
                break;
            case "-":
                result=num1-num2;
                break;
            case "*":
                result=num1*num2;
                break;
            case "/":
                result=num1/num2;
                break;    

            default:
                break;
        }
        display.setText(String.valueOf(result));
    }

    private void setOperator(String op) {
       num1=Double.parseDouble(display.getText());
       operator=op;
       display.clear();
    }
        
}