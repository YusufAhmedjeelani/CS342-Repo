
import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.util.Duration;
import com.example.demm.Card;
import java.util.ArrayList;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.paint.RadialGradient;

import static java.lang.System.exit;

// Define the BetScene class for the new scene
class BetScene extends Scene {

    public BetScene(VBox root, double width, double height) {
        super(root, width, height);

        // Create a linear gradient background
        LinearGradient gradient = new LinearGradient(
                0, // Start X 
                0, // Start Y
                0, // End X
                1, // End Y
                true, // Proportional
                javafx.scene.paint.CycleMethod.NO_CYCLE, // Cycle colors
                new Stop(0.1, javafx.scene.paint.Color.rgb(6, 60, 64)),
                new Stop(1.0, javafx.scene.paint.Color.rgb(34, 34, 34))
        );

        root.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, javafx.geometry.Insets.EMPTY)));

        // Create labels for "Player" and "Banker"
        Label field = new Label("Player: ");
        Label fieldBanker = new Label("Banker: ");

// Set font properties for labels
        field.setFont(Font.font("Verdana", FontWeight.BOLD, 24));
        fieldBanker.setFont(Font.font("Verdana", FontWeight.BOLD, 24));

// Introduce background colors, rounded corners, and padding
        field.setStyle("-fx-background-color: #32a852; -fx-background-radius: 5; -fx-padding: 5;");
        fieldBanker.setStyle("-fx-background-color: #a83232; -fx-background-radius: 5; -fx-padding: 5;");

// Set text color
        field.setTextFill(Color.WHITE);
        fieldBanker.setTextFill(Color.WHITE);

// Add drop shadow effect
        DropShadow dropShadow = new DropShadow();
        dropShadow.setRadius(5.0);
        dropShadow.setOffsetX(3.0);
        dropShadow.setOffsetY(3.0);
        dropShadow.setColor(Color.GRAY);
        field.setEffect(dropShadow);
        fieldBanker.setEffect(dropShadow);

        fieldBanker.setMaxWidth(Double.MAX_VALUE);

        // Create placeholders for player cards
        HBox playerCard = new HBox();

        // Create placeholders for bank cards
        HBox bankCard = new HBox();

        // Combine player and bank card placeholders horizontally
        HBox display = new HBox(150, playerCard, bankCard);

        // Combine labels horizontally
        HBox labelBox = new HBox(427, field, fieldBanker);

        // Add labels and card placeholders to the root
        root.getChildren().addAll(labelBox, display);

    }
}

public class BaccaratGame extends Application {

    ArrayList<com.example.demm.Card> playerHand;
    ArrayList<Card> bankerHand;
    BaccaratDealer theDealer;
    BaccaratGameLogic gameLogic = new BaccaratGameLogic();
    double currentBet;
    int control = 0;

    double totalWinnings = 0;
    int clickPlayer = 0;
    String betPlacedOn;
    int spacing = 400;
    int time = 2;

    int total = 0;
    int secSpacing = 400;

    public int getTotal() {
        return total;
    }

    private void setTotal(int total) {
        this.total += total;
    }

    public double getCurrentBet() {
        return currentBet;
    }

    public double evaluateWinnings() {
        double winnings = 0.0;
        String gameOutcome = gameLogic.whoWon(playerHand, bankerHand);

        switch (gameOutcome) {
            case "Player":
                if (betPlacedOn.equals("Player")) {
                    winnings = currentBet;
                }
                break;

            case "Banker":
                if (betPlacedOn.equals("Banker")) {
                    winnings = 0.95 * currentBet;
                }
                break;

            case "Draw":
                if (betPlacedOn.equals("Draw")) {
                    winnings = 8 * currentBet;
                }
                break;
        }

        return winnings;
    }

    public double totalWinnings() {
        this.totalWinnings += evaluateWinnings();
        return this.totalWinnings;
    }

    ImageView imageview(String imageName, int height, int width) {
        Image image = new Image(imageName);
        ImageView imageview = new ImageView(image);
        imageview.setFitHeight(height);
        imageview.setFitWidth(width);
        return imageview;
    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        primaryStage.setTitle("Welcome to Baccarat Game");
        theDealer = new BaccaratDealer();
        theDealer.generateDeck();
        theDealer.shuffleDeck();

        // Create a label for instructions
        Label labelOne = new Label("Press The Play Button To Start: ");
// Apply gradient color, shadow, and border effects
        labelOne.setStyle(
                "-fx-text-fill: linear-gradient(to bottom, #f7dc6f, #f39c12);"
                + // Gradient color
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 10, 0, 0, 0);"
                + // Shadow effect
                "-fx-font-family: 'Comic Sans MS';"
                + // Font family (Choose any font you like or have)
                "-fx-font-size: 30;"
                + // Font size
                "-fx-background-color: #2e4053;"
                + // Background color
                "-fx-background-radius: 10;"
                + // Rounded corners
                "-fx-padding: 20;" // Padding
        );
        labelOne.setMaxWidth(Double.MAX_VALUE);
        labelOne.setFont(Font.font(30));
        labelOne.setPadding(new Insets(200, 20, 15, 20));

// Define the play button
        Button play = new Button();

        ImageView playImage = imageview("greenp.PNG", 200, 200);
        play.setGraphic(playImage);
        play.setAlignment(Pos.CENTER);  // Explicitly set the alignment to CENTER

// Create a VBox to hold the label and the play button
        VBox vbox = new VBox(500); // 10 is the spacing between the children nodes
        vbox.getChildren().addAll(labelOne, play);
        vbox.setAlignment(Pos.CENTER);

// Add vbox to your scene or another layout
        // Create buttons with text for betting
        // Button styles
        String coolStyle = "-fx-background-color: linear-gradient(to bottom, #32a852, #217a3b); "
                + "-fx-border-radius: 20; "
                + "-fx-background-radius: 20; "
                + "-fx-padding: 10px 20px; "
                + "-fx-font-size: 16px; "
                + "-fx-text-fill: #ffffff; "
                + "-fx-effect: dropshadow(gaussian, #000000, 3, 0.5, 0, 1);";

        Button a1B = new Button("$1");
        a1B.setStyle(coolStyle);
        a1B.setVisible(false);

        Button a5B = new Button("$5");
        a5B.setStyle(coolStyle);
        a5B.setVisible(false);

        Button a10B = new Button("$10");
        a10B.setStyle(coolStyle);
        a10B.setVisible(false);

        Button a25B = new Button("$25");
        a25B.setStyle(coolStyle);
        a25B.setVisible(false);

        Button a50B = new Button("$50");
        a50B.setStyle(coolStyle);
        a50B.setVisible(false);

        Button a100B = new Button("$100");
        a100B.setStyle(coolStyle);
        a100B.setVisible(false);

        // Load images for player, banker, tie, and bet
        ImageView bankPic = imageview("bannk.png", 100, 100);
        ImageView playerPic = imageview("player.png", 100, 100);
        ImageView tPic = imageview("tie.png", 100, 100);
        ImageView betPic = imageview("BET.png", 50, 100);

        // Create a button for placing bets
        Button betButton = new Button();
        betButton.setGraphic(betPic);
        betButton.setVisible(false);

        // Create a horizontal box for bet amount buttons
        HBox boxOne = new HBox(a1B, a5B, a10B, a25B, a50B, a100B);
        boxOne.setSpacing(10);

        // Create a text field for displaying bet-related information
        TextField betTXTF = new TextField();
        betTXTF.setFont(Font.font(25));
        betTXTF.setEditable(false);

        // Create buttons for player, banker, and tie bets
        Button playerButton = new Button();
        playerButton.setGraphic(playerPic);
        playerButton.setVisible(false);

        Button bankerButton = new Button();
        bankerButton.setGraphic(bankPic);
        bankerButton.setVisible(false);

        Button tB = new Button();
        tB.setGraphic(tPic);
        tB.setVisible(false);

        play.setOnAction(event -> {
            // Hide the play button once it's clicked
            play.setVisible(false);

// Update the instruction label to guide the user on the next step
            labelOne.setText("Select: Player, Draw, or Bank to place your bet.");

// Display the player button to allow the user to place their bet
            playerButton.setVisible(true);

            bankerButton.setVisible(true);
            tB.setVisible(true);
            betButton.setVisible(true);
            a1B.setVisible(true);
            a5B.setVisible(true);
            a10B.setVisible(true);
            a25B.setVisible(true);
            a50B.setVisible(true);
            a100B.setVisible(true);
            play.setDisable(true);

        });

        // Create a menu item for exiting the application
        MenuItem exitMenuItem = new MenuItem("Exit");
        exitMenuItem.setOnAction(event -> {
            exit(0); // This line will exit the application
        });

        // Create a menu item for starting a new game (Fresh Start)
        MenuItem newGameMenuItem = new MenuItem("New Game");
        newGameMenuItem.setOnAction(event -> {
            playerHand.clear();
            bankerHand.clear();
            currentBet = 0;
            totalWinnings = 0;
            // Reset UI elements to their initial state
            playerButton.setDisable(false);
            bankerButton.setDisable(false);
            tB.setDisable(false);
            clickPlayer = 0;
            labelOne.setText("Press The Play Button To Start: ");

            try {
                start(primaryStage);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        });

        // Menu and MenuBar styles
        String menuBarStyle = "-fx-background-color: linear-gradient(to bottom, #217a3b, #32a852); "
                + "-fx-border-radius: 5; "
                + "-fx-padding: 5px;";

        String menuStyle = "-fx-text-fill: #ffffff; "
                + "-fx-font-size: 16px; "
                + "-fx-font-weight: bold;";

        String menuItemStyle = "-fx-text-fill: #217a3b; "
                + "-fx-font-size: 14px; "
                + "-fx-padding: 5px 10px;";

// Create a File menu and add the exit and new game items to it
        Menu fileMenu = new Menu("Options");
        fileMenu.setStyle(menuStyle);

// Applying styles to individual menu items
        exitMenuItem.setStyle(menuItemStyle);
        newGameMenuItem.setStyle(menuItemStyle);

        fileMenu.getItems().addAll(exitMenuItem, newGameMenuItem);

// Create a MenuBar and add the File menu to it
        MenuBar menuBar = new MenuBar();
        menuBar.setStyle(menuBarStyle);
        menuBar.getMenus().addAll(fileMenu);

        HBox myHBoxOne = new HBox(160, playerButton, play);

        VBox bankAndTie = new VBox(70, tB, bankerButton);

        // Create a vertical box for player, banker, tie buttons
        VBox myBox = new VBox(myHBoxOne, bankAndTie);

        // Create a horizontal box for bet amount buttons and the main bet button
        HBox boXes = new HBox(170, boxOne, betButton);

        // Create a vertical box for the text field and horizontal boxes
        VBox boxTwo = new VBox(15, betTXTF, boXes);
        betTXTF.setStyle(
                "-fx-text-fill: linear-gradient(to bottom, #f7dc6f, #f39c12);"
                + // Gradient color
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.8), 10, 0, 0, 0);"
                + // Shadow effect
                "-fx-font-family: 'Comic Sans MS';"
                + // Font family (Choose any font you like or have)
                "-fx-font-size: 30;"
                + // Font size
                "-fx-background-color: #2e4053;"
                + // Background color
                "-fx-background-radius: 10;"
                + // Rounded corners
                "-fx-padding: 20;");
        betTXTF.setVisible(false);

        // Create a vertical box for the bet buttons and bet amount controls
        VBox mySecBox = new VBox(100, myBox, boxTwo);

        // Event handler for the playerButton
        playerButton.setOnAction(event -> {
            bankerButton.setDisable(true);
            tB.setDisable(true);
            clickPlayer = 1;
            playerButton.setText("Placed");
            betTXTF.setVisible(true);
            betPlacedOn = "Player";

            betTXTF.setText("CLick On Any Of The Amounts Below to add Amount: $" + currentBet);

        });

        a1B.setOnAction(event -> {
            if (clickPlayer != 0) {
                setTotal(1);
                currentBet += 1;
                betTXTF.setText("CLick On Any Of The Amounts Below to add Amount: $" + currentBet);

            } else {
                betTXTF.setVisible(true);
                betTXTF.setText("Choose your Bet First");
            }
        });

        a5B.setOnAction(event -> {
            if (clickPlayer != 0) {
                setTotal(5);
                currentBet += 5;
                betTXTF.setText("CLick On Any Of The Amounts Below to add Amount: $" + currentBet);
            } else {
                betTXTF.setVisible(true);
                betTXTF.setText("Choose your Bet First");
            }
        });

        a10B.setOnAction(event -> {
            if (clickPlayer != 0) {
                setTotal(10);
                currentBet += 10;
                betTXTF.setText("CLick On Any Of The Amounts Below to add Amount: $" + currentBet);
            } else {
                betTXTF.setVisible(true);
                betTXTF.setText("Choose your Bet First");
            }
        });

        a25B.setOnAction(event -> {
            if (clickPlayer != 0) {
                setTotal(25);
                currentBet += 25;
                betTXTF.setText("CLick On Any Of The Amounts Below to add Amount: $" + currentBet);
            } else {
                betTXTF.setVisible(true);
                betTXTF.setText("Choose your Bet First");
            }
        });

        a50B.setOnAction(event -> {
            if (clickPlayer != 0) {
                setTotal(50);
                currentBet += 50;
                betTXTF.setText("CLick On Any Of The Amounts Below to add Amount: $" + currentBet);

            } else {
                betTXTF.setVisible(true);
                betTXTF.setText("Choose your Bet First");
            }
        });

        a100B.setOnAction(event -> {
            if (clickPlayer != 0) {
                setTotal(100);
                currentBet += 100;
                betTXTF.setText("CLick On Any Of The Amounts Below to add Amount: $" + currentBet);
            } else {
                betTXTF.setVisible(true);
                betTXTF.setText("Choose your Bet First");
            }
        });

        // Event handler for bankerButton
        bankerButton.setOnAction(event -> {
            playerButton.setDisable(true);
            tB.setDisable(true);
            clickPlayer = 2;
            bankerButton.setText("Placed");
            betTXTF.setVisible(true);
            betPlacedOn = "Banker";
            betTXTF.setText("CLick On Any Of The Amounts Below to add Amount: $" + currentBet);

        });

        // Event handler for tB
        tB.setOnAction(event -> {
            playerButton.setDisable(true);
            bankerButton.setDisable(true);
            clickPlayer = 3;
            tB.setText("Placed");
            betTXTF.setVisible(true);
            betPlacedOn = "Draw";
            betTXTF.setText("CLick On Any Of The Amounts Below to add Amount: $" + currentBet);

        });

        // Event handler for the main betButton
        betButton.setOnAction(event -> {
            int sizeCheck = theDealer.deckSize();
            if (sizeCheck < 4) {
                theDealer.generateDeck();
                theDealer.shuffleDeck();
            }
            playerHand = theDealer.dealHand();
            bankerHand = theDealer.dealHand();
            // Create a VBox for the bet scene
            VBox betLayout = new VBox();
            BetScene betScene = new BetScene(betLayout, 800, 800);
            //Stage betStage = new Stage();
            primaryStage.setScene(betScene);
            primaryStage.show();

            // Create a new BaccaratDealer
            System.out.println(theDealer.deckSize());

            // Create HBox for displaying player's first card
            HBox clientCard1 = new HBox();
            ImageView playerCard1ImageView = imageview(playerHand.get(0).getCardImageView(), 200, 150);
            clientCard1.getChildren().add(playerCard1ImageView);

// Create HBox for displaying player's second card
            HBox clientCard2 = new HBox();
            ImageView playerCard2ImageView = imageview(playerHand.get(1).getCardImageView(), 200, 150);
            clientCard2.getChildren().add(playerCard2ImageView);

// Create HBox for player's cards
            HBox playerCard = new HBox(15, clientCard1, clientCard2);
            VBox thirdCard = new VBox(10);

            // Styling properties
            String labelBackground = "-fx-background-color: linear-gradient(to top, #003366, #0066cc);";
            String labelTextColor = "-fx-text-fill: #ffffff;";
            String labelBorderColor = "-fx-border-color: #ffffff;";
            String labelBorderRadius = "-fx-border-radius: 10;";
            String labelPadding = "-fx-padding: 10px;";
            String labelFontStyle = "-fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-font-size: 30px;";

// Apply styles to the labels
            String commonLabelStyle = labelBackground + labelTextColor + labelBorderColor
                    + labelBorderRadius + labelPadding + labelFontStyle;

// Create a text field for displaying "Bet Placed On" information
            Label betPlay = new Label("Bet Placed on: " + betPlacedOn);
            betPlay.setStyle(commonLabelStyle);

// Create a text field for displaying "Bet Amount" information
            Label betAmount = new Label("Bet Amount: $" + getTotal());
            betAmount.setStyle(commonLabelStyle);

            if (gameLogic.whoWon(playerHand, bankerHand) == "Player") {
                control = control * 2;
            }

// Create a text field for displaying winnings
            Label winnings = new Label("Winnings: $" + totalWinnings);
            winnings.setStyle(commonLabelStyle);

            thirdCard.getChildren().add(playerCard);
            VBox playerDrawCard = new VBox();
            VBox bankerDrawCard = new VBox();
            Card banker = theDealer.drawOne();

            if (gameLogic.evaluatePlayerDraw(playerHand)) {
                spacing = 180;
                Card drawPlayer = theDealer.drawOne();
                ImageView cardImageView = imageview(drawPlayer.getCardImageView(), 200, 150);
                playerDrawCard.getChildren().add(cardImageView);
                thirdCard.getChildren().add(playerDrawCard);
                playerHand.add(drawPlayer);
                time = 5;
                playerDrawCard.setVisible(false);
                PauseTransition pauseOne = new PauseTransition(Duration.seconds(4));
                pauseOne.setOnFinished(e1 -> {
                    playerDrawCard.setVisible(true);

                });
                pauseOne.play();

                if (gameLogic.evaluateBankerDraw(bankerHand, playerHand.get(2))) {
                    ImageView bankerImageView = imageview(banker.getCardImageView(), 200, 150);
                    bankerDrawCard.getChildren().add(bankerImageView);
                    bankerDrawCard.setVisible(false);
                    bankerHand.add(banker);
                    secSpacing = 300;
                    time = 6;
                    PauseTransition pauseTwo = new PauseTransition(Duration.seconds(5));
                    pauseTwo.setOnFinished(e2 -> {
                        bankerDrawCard.setVisible(true);
                    });
                    pauseTwo.play();
                } else {
                    secSpacing = 500;
                }
            } else {
                time = 2;
                spacing = 400;
                secSpacing = 500;
            }
            int totalPlayer = gameLogic.handTotal(playerHand);
            int bankerTotal = gameLogic.handTotal(bankerHand);
            HBox betAgainOne = new HBox(winnings);

            // Create a VBox for testing area and displaying information
            VBox testArea = new VBox(10, betPlay, betAmount, betAgainOne);

            // Create a VBox for the font display and related controls
            VBox fontDis = new VBox(spacing, thirdCard, testArea);

            // Create an HBox for displaying the main content
            HBox display = new HBox(150, fontDis);

            // Add display to the betLayout
            betLayout.getChildren().add(display);

            // Pause before displaying bank's cards
            PauseTransition pause = new PauseTransition(Duration.seconds(2));
            pause.setOnFinished(e -> {
                // Create HBox for displaying banker's first card
                HBox clientCard3 = new HBox();
                ImageView bankerCard1ImageView = imageview(bankerHand.get(0).getCardImageView(), 200, 150);
                clientCard3.getChildren().add(bankerCard1ImageView);

                // Create HBox for displaying banker's second card
                HBox clientCard4 = new HBox();
                ImageView bankerCard2ImageView = imageview(bankerHand.get(1).getCardImageView(), 200, 150);
                clientCard4.getChildren().add(bankerCard2ImageView);

                // RotateTransition code for banker's first and second cards has been removed.
                VBox bankerThirdCard = new VBox(15, clientCard3, bankerDrawCard);
                VBox holdMenu = new VBox(secSpacing, bankerThirdCard, menuBar);
                VBox holdBet = new VBox(500, clientCard4, betButton);
                HBox bankerCard = new HBox(15, holdMenu, holdBet);

                display.getChildren().add(bankerCard);
            });

            pause.play();
            totalWinnings();
            PauseTransition pauseFour = new PauseTransition(Duration.seconds(time));
            pauseFour.setOnFinished(eveOne -> {
                betPlay.setText("Player Total: " + totalPlayer + " |Banker Total: " + bankerTotal);

                // Styling for betPlay
                betPlay.setStyle("-fx-font: bold 22px 'Verdana'; -fx-text-fill: #0066cc; -fx-background-color: #f2f2f2; -fx-padding: 10px; -fx-border-radius: 10; -fx-background-radius: 10;");

                String word = gameLogic.whoWon(playerHand, bankerHand);
                String output = "";
                String feedbackMessage = "";

                switch (word) {
                    case "Draw":
                        output = "The game resulted in a draw.";
                        feedbackMessage = betPlacedOn.equals("Draw")
                                ? "Congratulations, your prediction was accurate. You've won!"
                                : "Unfortunately, your bet on " + betPlacedOn + " did not win.";
                        break;
                    case "Player":
                        output = "The Player has won.";
                        feedbackMessage = betPlacedOn.equals("Player")
                                ? "Congratulations, your prediction on Player's victory was accurate. You've won!"
                                : "Unfortunately, your bet on " + betPlacedOn + " did not win.";
                        break;
                    case "Banker":
                        output = "The Banker has won.";
                        feedbackMessage = betPlacedOn.equals("Banker")
                                ? "Congratulations, your prediction on Banker's victory was accurate. You've won!"
                                : "Unfortunately, your bet on " + betPlacedOn + " did not win.";
                        break;
                }

                // Styling for betAmount
                betAmount.setText(output);
                betAmount.setStyle("-fx-font: bold 25px 'Verdana'; -fx-text-fill: #0066cc; -fx-background-color: #f2f2f2; -fx-underline: true; -fx-padding: 10px; -fx-border-radius: 10; -fx-background-radius: 10;");

                // Styling for winnings
                winnings.setText(feedbackMessage);
                winnings.setStyle("-fx-font: bold 24px 'Verdana'; -fx-text-fill: #ffffff; -fx-effect: dropshadow(three-pass-box, black, 5, 0.5, 0, 0); -fx-background-color: linear-gradient(to top, #ffa726, #ff9800); -fx-padding: 10px; -fx-border-radius: 10; -fx-background-radius: 10;");
                winnings.setBorder(new Border(new BorderStroke(Color.ORANGE, BorderStrokeStyle.SOLID, new CornerRadii(5.0), BorderWidths.DEFAULT)));

            });

            pauseFour.play();

        });

        // Create a VBox for the main content
        VBox root = new VBox(20, labelOne, mySecBox);
        labelOne.setAlignment(Pos.CENTER);

// Add a drop shadow effect to the label
        DropShadow shadow = new DropShadow();
        shadow.setOffsetY(3.0);
        shadow.setOffsetX(3.0);
        shadow.setColor(Color.GRAY);
        labelOne.setEffect(shadow);

// Create a radial gradient background
        RadialGradient gradient = new RadialGradient(
                0, // Focus angle
                0, // Focus distance
                0.5, // Center X
                0.5, // Center Y
                0.6, // Radius
                true, // Proportional
                javafx.scene.paint.CycleMethod.NO_CYCLE, // Cycle colors
                new Stop(0.1, Color.rgb(6, 60, 64)),
                new Stop(1.0, Color.rgb(4, 40, 44))
        );

        root.setBackground(new Background(new BackgroundFill(gradient, CornerRadii.EMPTY, javafx.geometry.Insets.EMPTY)));

// Create the main scene without a fixed size
        Scene scene = new Scene(root);

// Set the scene to the primary stage
        primaryStage.setScene(scene);

// Adjust the stage size to fit its content
        primaryStage.sizeToScene();

        primaryStage.show();

    }
}
