package view;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

/**
 * Class to display and set information about coin and score.
 */
public class CoinScoreInfo {

    private static final String SCORE = "Score: ";
    private static final String COIN = "Coin: ";

    private final Label score;
    private final Label coin;

    /**
     * LevelInfo constructor.
     */
    public CoinScoreInfo() {
        score = new Label("0");
        coin = new Label("0");
    }

    /**
     * Method to set player score.
     * 
     * @param score : score to set
     */
    public void setScore(final String score) {
        this.score.setText(SCORE + score);
    }

    /**
     * Method to set player coin.
     * 
     * @param coin : coin to set
     */
    public void setCoin(final String coin) {
        this.coin.setText(COIN + coin);
    }

    /**
     * Return an HBox with the information.
     * 
     * @return an HBox with the information.
     */
    public HBox getHBox() {
        final HBox infoBox = new HBox();
        infoBox.getChildren().addAll(score, coin);
        return infoBox;
    }
}
