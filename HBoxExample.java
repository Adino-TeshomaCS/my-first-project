
// 1. Import JavaFX Application class
import javafx.application.Application;

// 2. Import Scene class
import javafx.scene.Scene;

// 3. Import Button class
import javafx.scene.control.Button;

// 4. Import HBox layout
import javafx.scene.layout.HBox;

// 5. Import Stage class
import javafx.stage.Stage;


// 6. Create HBoxExample class
public class HBoxExample extends Application {

    // 7. JavaFX start method
    @Override
    public void start(Stage stage) {

        // 8. CREATE BUTTONS

        // Create the first button.
        Button b1 = new Button("One");

        // Create the second button.
        Button b2 = new Button("Two");

        // Create the third button.
        Button b3 = new Button("Three");


        // 9. CREATE HBOX LAYOUT

        // HBox arranges nodes horizontally.
        // 10 means 10 pixels spacing between buttons.
        HBox root = new HBox(10);


        // 10. ADD BUTTONS TO HBOX

        // getChildren() accesses child nodes.
        // addAll() adds all three buttons.
        root.getChildren().addAll(b1, b2, b3);


        // 11. CREATE SCENE

        // 400 = Width.
        // 200 = Height.
        Scene scene = new Scene(root, 400, 200);


        // 12. SET SCENE ON STAGE

        stage.setScene(scene);


        // 13. SET WINDOW TITLE

        stage.setTitle("HBox Example");


        // 14. DISPLAY WINDOW

        stage.show();

    } // End of start()


    // 15. MAIN METHOD
    public static void main(String[] args) {

        // Start JavaFX application.
        launch(args);

    } // End of main()

} // End of class
