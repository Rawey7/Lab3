package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.List;

public class Main extends Application {

    // Lab3: parameters that come from the command line
    private static int MaxAtmpt;   // n
    private static int BlockTime;  // t

    @Override
    public void start(Stage primaryStage) throws Exception {

        //  Lab3: read n and t from program arguments
        List<String> args = getParameters().getRaw();

        if (args.size() != 2) {
            System.out.println("Error: the program expects exactly two parameters: n and t.");
            System.out.println("Usage: java Main <n> <t>");
            System.out.println("n = maximal number of failed attempts");
            System.out.println("t = blocking time in seconds");
            System.exit(1);
        }

        try {
            MaxAtmpt = Integer.parseInt(args.get(0));   // n
            BlockTime = Integer.parseInt(args.get(1));  // t
        } catch (NumberFormatException e) {
            System.out.println("Error: n and t must be integers.");
            System.exit(1);
        }

        //  Load FXML and pass n,t to the controller
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Rayan.fxml"));
        Parent root = loader.load();

        LoginController controller = loader.getController();
        controller.SetLimit(MaxAtmpt, BlockTime);


        primaryStage.setTitle("Login");
        primaryStage.setScene(new Scene(root));
        primaryStage.setResizable(true);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
