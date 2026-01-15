import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.InputStream;

public class JavaFXTemplate extends Application {
    private Stage primaryStage;
    private double balance;
    private double betAmount;
    public static void main(String[] args) {
        launch(args);
    }
    @Override
    //main
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;
        primaryStage.setTitle("Blackjack Game");
        goToMenu();
    }

    private void goToMenu() {
        //the main scene
        Label welcomeLabel = new Label("Welcome to Black Jack");
        welcomeLabel.setStyle("-fx-font-size: 44px; -fx-text-fill: white; -fx-font-weight: bold");
        VBox.setMargin(welcomeLabel, new Insets(0, 0, 20, 0));

        Button startButton = new Button("Start");
        NoMoney(welcomeLabel, startButton);
    }

    private void gameOver(){
        Label noMoneyLabel = new Label("You ran out of money");
        noMoneyLabel.setStyle("-fx-font-size: 44px; -fx-text-fill: white; -fx-font-weight: bold");
        VBox.setMargin(noMoneyLabel, new Insets(0, 0, 20, 0));

        Button startButton = new Button("Play Again");
        NoMoney(noMoneyLabel, startButton);
    }

    private void NoMoney(Label noMoneyLabel, Button startButton) {
        startButton.setOnAction(e -> goSetBalance());

        Button exitButton = new Button("Exit");
        exitButton.setOnAction(e -> primaryStage.close());

        VBox vbox = new VBox(10, noMoneyLabel, startButton, exitButton);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(100,15,15,15));
        vbox.setStyle("-fx-background-color: #025607;");

        primaryStage.setScene(new Scene(vbox, 700, 500));
        primaryStage.show();
    }

    //balance scene
    private void goSetBalance(){
        this.balance = 0;

        Label balanceLabel = new Label("Enter your balance");
        balanceLabel.setStyle("-fx-font-size: 34px; -fx-text-fill: white; -fx-font-weight: bold");
        balanceLabel.setAlignment(Pos.CENTER);
        VBox.setMargin(balanceLabel, new Insets(20, 0, 10, 0));

        TextField balanceText = new TextField();
        balanceText.setPromptText("Balance");
        balanceText.setPromptText("Enter here");
        balanceText.setMaxWidth(200);

        Button submitButton = new Button("Submit");
        submitButton.setOnAction(e -> {
            try {
                this.balance = Integer.parseInt(balanceText.getText());
                if(this.balance > 0){
                    goSetBet();
                }
            } catch (NumberFormatException ex) {
                balanceText.setPromptText("Please enter a valid number");
            }
        });

        VBox.setMargin(balanceText, new Insets(0, 0, 20, 0));
        VBox vbox = new VBox(10, balanceLabel, balanceText,submitButton);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(15));
        vbox.setStyle("-fx-background-color: #025607;");

        primaryStage.setScene(new Scene(vbox, 700, 500));
    }

    private void goSetBet(){
        this.betAmount = 0;

        Label balanceLabel = new Label ("Balance:  $" + this.balance);
        balanceLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: white; -fx-font-weight: bold");

        Label betLabel = new Label("Enter Bet Amount");
        betLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: white; -fx-font-weight: bold");
        betLabel.setAlignment(Pos.CENTER);
        VBox.setMargin(betLabel, new Insets(20, 0, 10, 0));

        //user bet amount
        TextField betText = new TextField();
        betText.setPromptText("Enter Bet");
        betText.setMaxWidth(200);

        Button submitButton = getSubmitButton(betText);

        VBox vbox = new VBox(10,balanceLabel,betLabel, betText, submitButton);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(15));
        vbox.setStyle("-fx-background-color: #025607;");

        primaryStage.setScene(new Scene(vbox, 700, 500));
    }

    private Button getSubmitButton(TextField betText) {
        Button submitButton = new Button("Submit");
        submitButton.setOnAction(e -> {
            try {
                double betAmount = Double.parseDouble(betText.getText());
                if(betAmount > 0 && betAmount <= balance){
                    this.betAmount = betAmount;
                    this.balance -= betAmount;
                    goToGame();
                }
                else {
                    betText.setText("Invalid bet amount");
                    betText.setPromptText("Invalid bet amount");
                    betText.clear();
                }
            } catch (NumberFormatException ex) {
                betText.setPromptText("Please enter a valid number");
            }
        });
        return submitButton;
    }

    private ImageView getCardImageView(String rank, String suit) {
        String imagePath = "/cards/" + rank + "-" + suit + ".png";
        InputStream is = getClass().getResourceAsStream(imagePath);
        ImageView imageView = new ImageView(new Image(is));
        imageView.setFitWidth(100);
        imageView.setFitHeight(150);
        return imageView;
    }

    //starting the game
    private void goToGame() {
        BlackjackGame game = new BlackjackGame();
        game.balance = this.balance;
        game.currentBet = this.betAmount;

        HBox balanceBox = new HBox(10);
        balanceBox.setAlignment(Pos.TOP_LEFT);

        Label balanceLabel = new Label ("Balance:  $" + game.balance);
        balanceLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: white; -fx-font-weight: bold");

        HBox playerCard = new HBox(10);
        playerCard.setAlignment(Pos.CENTER);
        game.playerHand.clear();
        game.playerHand.addAll(game.theDealer.dealHand());
        for(Card card : game.playerHand){
            playerCard.getChildren().add(getCardImageView(String.valueOf(card.getValue()), card.getSuit()));
        }

        //bankers cards
        HBox bankerCard = new HBox(10);
        bankerCard.setAlignment(Pos.CENTER);

        String imagePath = "/cards/BACK.png";
        InputStream is = getClass().getResourceAsStream(imagePath);
        ImageView hiddenCardView = new ImageView(new Image(is));
        hiddenCardView.setFitWidth(100);
        hiddenCardView.setFitHeight(150);

        game.bankerHand.clear();
        game.bankerHand.addAll(game.theDealer.dealHand());
        bankerCard.getChildren().addAll(hiddenCardView, getCardImageView(String.valueOf(game.bankerHand.get(1).getValue()), game.bankerHand.get(1).getSuit()));


        Button hitButton = new Button("Hit");
        Button standButton = new Button("Stay");

        HBox actionButtons = new HBox(10, hitButton, standButton);
        actionButtons.setAlignment(Pos.CENTER);

        VBox vbox = new VBox(20,balanceLabel,bankerCard, playerCard, actionButtons);

        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(15));
        vbox.setStyle("-fx-background-color: #025607;");


        if(game.gameLogic.handTotal(game.playerHand) == 21){
            hitButton.setVisible(false);
            standButton.setVisible(false);
            Label blackJackLabel = new Label("Black Jack");
            this.balance += this.betAmount * 2.5;
            game.totalWinnings += this.betAmount * 2.5;
            newRound(actionButtons, vbox, blackJackLabel);
        }

        else if (game.gameLogic.handTotal(game.playerHand) == 21 && game.gameLogic.handTotal(game.bankerHand) == 21){
            Label drawLabel = new Label("Draw");
            newRound(actionButtons,vbox,drawLabel);
        }

        hitButton.setOnAction(e -> {
            Card newCard = game.theDealer.drawOne();
            game.playerHand.add(newCard);
            // add another card to the players hand
            playerCard.getChildren().add(getCardImageView(String.valueOf(newCard.getValue()), newCard.getSuit()));
            if (game.gameLogic.handTotal(game.playerHand) > 21) {
                this.balance += game.evaluateWinnings();
                standButton.setVisible(false);
                hitButton.setVisible(false);

                Label bustLabel = new Label("Bust");
                newRound(actionButtons, vbox, bustLabel);
            }
        });

        standButton.setOnAction(e -> {
            bankerCard.getChildren().remove(hiddenCardView);
            bankerCard.getChildren().add(getCardImageView(String.valueOf(game.bankerHand.get(0).getValue()), game.bankerHand.get(0).getSuit()));

            while (game.gameLogic.evaluateBankerDraw(game.bankerHand)) {
                Card newCard = game.theDealer.drawOne();

                game.bankerHand.add(newCard);
                bankerCard.getChildren().add(getCardImageView(String.valueOf(newCard.getValue()), newCard.getSuit()));
            }

            this.balance += game.evaluateWinnings();

            if(game.gameLogic.handTotal(game.playerHand) > game.gameLogic.handTotal(game.bankerHand) && game.gameLogic.handTotal(game.playerHand) <= 21 || game.gameLogic.handTotal(game.bankerHand) > 21){
                standButton.setVisible(false);
                hitButton.setVisible(false);

                Label winLabel = new Label("You Win");

                newRound(actionButtons, vbox, winLabel);
            }
            else if (game.gameLogic.handTotal(game.bankerHand) > game.gameLogic.handTotal(game.playerHand) && game.gameLogic.handTotal(game.bankerHand) <= 21 || game.gameLogic.handTotal(game.playerHand) > 21){
                Label bustLabel = new Label("Dealer Wins");
                newRound(actionButtons, vbox, bustLabel);
            }
            else {
                Label bustLabel = new Label("Draw");
                newRound(actionButtons, vbox, bustLabel);
            }

            standButton.setDisable(true);
            hitButton.setDisable(true);

        });

        primaryStage.setScene(new Scene(vbox, 700, 500));
    }

    private void newRound(HBox actionButtons, VBox vbox, Label bustLabel) {
        bustLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: white; -fx-font-weight: bold");
        if(this.balance == 0){
            gameOver();
        }
        Button newRoundButton = new Button("New Round");
        newRoundButton.setOnAction(event -> {
            vbox.getChildren().clear();
            goSetBet();
        });

        actionButtons.getChildren().clear();
        actionButtons.getChildren().addAll(bustLabel, newRoundButton);
    }

}